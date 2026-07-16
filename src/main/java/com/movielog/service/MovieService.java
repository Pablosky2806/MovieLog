package com.movielog.service;

import com.movielog.client.OmdbClient;
import com.movielog.client.dto.OmdbMovieResponse;
import com.movielog.client.dto.OmdbSearchResponse;
import com.movielog.dto.*;
import com.movielog.model.MovieEntry;
import com.movielog.model.WatchStatus;
import com.movielog.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final OmdbClient omdbClient;

    public List<MovieSearchItemResponse> searchMovies(String title) {
        List<OmdbSearchResponse.OmdbSearchItem> omdbResults = omdbClient.searchMoviesByTitle(title);
        return omdbResults.stream()
                .map(this::mapToSearchItemResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public MovieResponse createMovie(CreateMovieRequest request) {
        if (movieRepository.existsByImdbId(request.getImdbId())) {
            throw new RuntimeException("Movie with IMDB ID " + request.getImdbId() + " already exists in your list");
        }

        OmdbMovieResponse omdbMovie = omdbClient.getMovieByImdbId(request.getImdbId());

        MovieEntry movieEntry = MovieEntry.builder()
                .imdbId(omdbMovie.getImdbId())
                .title(omdbMovie.getTitle())
                .year(omdbMovie.getYear())
                .poster(omdbMovie.getPoster())
                .genre(omdbMovie.getGenre())
                .plot(omdbMovie.getPlot())
                .status(request.getStatus())
                .build();

        MovieEntry saved = movieRepository.save(movieEntry);
        return mapToResponse(saved);
    }

    public List<MovieResponse> getAllMovies(WatchStatus status) {
        List<MovieEntry> movies;
        if (status != null) {
            movies = movieRepository.findByStatus(status);
        } else {
            movies = movieRepository.findAll();
        }
        return movies.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public MovieResponse getMovieById(Long id) {
        MovieEntry movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        return mapToResponse(movie);
    }

    @Transactional
    public MovieResponse updateMovie(Long id, UpdateMovieRequest request) {
        MovieEntry movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));

        if (request.getStatus() != null) {
            movie.setStatus(request.getStatus());
        }
        if (request.getUserRating() != null) {
            movie.setUserRating(request.getUserRating());
        }
        if (request.getUserNotes() != null) {
            movie.setUserNotes(request.getUserNotes());
        }

        MovieEntry updated = movieRepository.save(movie);
        return mapToResponse(updated);
    }

    @Transactional
    public void deleteMovie(Long id) {
        if (!movieRepository.existsById(id)) {
            throw new RuntimeException("Movie not found with id: " + id);
        }
        movieRepository.deleteById(id);
    }

    public MovieStatsResponse getStats() {
        List<MovieEntry> allMovies = movieRepository.findAll();
        
        long totalMovies = allMovies.size();
        
        double averageRating = allMovies.stream()
                .filter(m -> m.getUserRating() != null)
                .mapToInt(MovieEntry::getUserRating)
                .average()
                .orElse(0.0);
        
        Map<WatchStatus, Long> countByStatus = allMovies.stream()
                .collect(Collectors.groupingBy(
                        MovieEntry::getStatus,
                        Collectors.counting()
                ));

        return MovieStatsResponse.builder()
                .totalMovies(totalMovies)
                .averageRating(averageRating)
                .countByStatus(countByStatus)
                .build();
    }

    private MovieResponse mapToResponse(MovieEntry movie) {
        return MovieResponse.builder()
                .id(movie.getId())
                .imdbId(movie.getImdbId())
                .title(movie.getTitle())
                .year(movie.getYear())
                .poster(movie.getPoster())
                .genre(movie.getGenre())
                .plot(movie.getPlot())
                .status(movie.getStatus())
                .userRating(movie.getUserRating())
                .userNotes(movie.getUserNotes())
                .createdAt(movie.getCreatedAt())
                .updatedAt(movie.getUpdatedAt())
                .build();
    }

    private MovieSearchItemResponse mapToSearchItemResponse(OmdbSearchResponse.OmdbSearchItem item) {
        return MovieSearchItemResponse.builder()
                .imdbId(item.getImdbId())
                .title(item.getTitle())
                .year(item.getYear())
                .type(item.getType())
                .poster(item.getPoster())
                .build();
    }
}

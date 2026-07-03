package com.movielog.repository;

import com.movielog.model.MovieEntry;
import com.movielog.model.WatchStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MovieRepository extends JpaRepository<MovieEntry, Long> {

    Optional<MovieEntry> findByImdbId(String imdbId);

    List<MovieEntry> findByStatus(WatchStatus status);

    boolean existsByImdbId(String imdbId);
}

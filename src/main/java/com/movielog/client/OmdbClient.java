package com.movielog.client;

import com.movielog.client.dto.OmdbMovieResponse;
import com.movielog.client.dto.OmdbSearchResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Component
public class OmdbClient {

    private final RestTemplate restTemplate;
    private final String omdbApiUrl;
    private final String omdbApiKey;

    public OmdbClient(RestTemplate restTemplate,
                      @Value("${omdb.api.url}") String omdbApiUrl,
                      @Value("${omdb.api.key}") String omdbApiKey) {
        this.restTemplate = restTemplate;
        this.omdbApiUrl = omdbApiUrl;
        this.omdbApiKey = omdbApiKey;
    }

    public List<OmdbSearchResponse.OmdbSearchItem> searchMoviesByTitle(String title) {
        String url = UriComponentsBuilder.fromHttpUrl(omdbApiUrl)
                .queryParam("apikey", omdbApiKey)
                .queryParam("s", title)
                .queryParam("type", "movie")
                .toUriString();

        OmdbSearchResponse response = restTemplate.getForObject(url, OmdbSearchResponse.class);
        
        if (response == null || !"True".equals(response.getResponse())) {
            return List.of();
        }
        
        return response.getSearch();
    }

    public OmdbMovieResponse getMovieByImdbId(String imdbId) {
        String url = UriComponentsBuilder.fromHttpUrl(omdbApiUrl)
                .queryParam("apikey", omdbApiKey)
                .queryParam("i", imdbId)
                .queryParam("plot", "full")
                .toUriString();

        OmdbMovieResponse response = restTemplate.getForObject(url, OmdbMovieResponse.class);
        
        if (response == null || !"True".equals(response.getResponse())) {
            throw new RuntimeException("Movie not found in OMDB: " + imdbId);
        }
        
        return response;
    }
}

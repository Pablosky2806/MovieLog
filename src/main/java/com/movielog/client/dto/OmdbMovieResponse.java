package com.movielog.client.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class OmdbMovieResponse {

    @JsonProperty("imdbID")
    private String imdbId;

    private String title;

    private String year;

    private String poster;

    private String genre;

    private String plot;

    @JsonProperty("Response")
    private String response;

    private String error;
}

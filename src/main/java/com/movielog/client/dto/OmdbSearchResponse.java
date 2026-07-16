package com.movielog.client.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class OmdbSearchResponse {

    private List<OmdbSearchItem> search;

    @JsonProperty("totalResults")
    private String totalResults;

    @JsonProperty("Response")
    private String response;

    private String error;

    @Data
    public static class OmdbSearchItem {
        @JsonProperty("imdbID")
        private String imdbId;

        private String title;

        private String year;

        private String type;

        private String poster;
    }
}

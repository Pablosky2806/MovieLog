package com.movielog.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class MovieSearchItemResponse {

    private String imdbId;
    private String title;
    private String year;
    private String type;
    private String poster;
}

package com.movielog.dto;

import com.movielog.model.WatchStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class MovieResponse {

    private Long id;
    private String imdbId;
    private String title;
    private String year;
    private String poster;
    private String genre;
    private String plot;
    private WatchStatus status;
    private Integer userRating;
    private String userNotes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

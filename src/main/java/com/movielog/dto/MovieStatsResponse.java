package com.movielog.dto;

import com.movielog.model.WatchStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
@AllArgsConstructor
public class MovieStatsResponse {

    private long totalMovies;
    private double averageRating;
    private Map<WatchStatus, Long> countByStatus;
}

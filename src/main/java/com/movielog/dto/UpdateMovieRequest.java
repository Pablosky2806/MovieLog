package com.movielog.dto;

import com.movielog.model.WatchStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class UpdateMovieRequest {

    private WatchStatus status;

    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 10, message = "Rating must be at most 10")
    private Integer userRating;

    private String userNotes;
}

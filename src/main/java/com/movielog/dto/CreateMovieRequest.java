package com.movielog.dto;

import com.movielog.model.WatchStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateMovieRequest {

    @NotBlank(message = "IMDB ID is required")
    private String imdbId;

    private WatchStatus status = WatchStatus.WANT_TO_WATCH;
}

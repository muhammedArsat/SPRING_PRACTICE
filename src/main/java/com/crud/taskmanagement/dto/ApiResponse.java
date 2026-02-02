package com.crud.taskmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "Standard API response wrapper")
public class ApiResponse<T> {

    @Schema(example = "200")
    private int status;

    @Schema(example = "Operation completed successfully")
    private String message;

    @Schema(example = "true")
    private boolean success;

    @Schema(description = "Actual response data")
    private T data;
}

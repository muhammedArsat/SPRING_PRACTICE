package com.crud.taskmanagement.dto.task;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "Task response details")
public class TaskResponse {
    @Schema(example = "101")
    private Long id;
    @Schema(example = "Prepare sprint report")
    private String title;
    @Schema(description = "Detailed report of the task")
    private String description;
    @Schema(example = "true")
    private boolean isCompleted;
}

package com.crud.taskmanagement.dto.task;

import lombok.Data;

@Data
public class UpdateTaskRequest {
    private String title;
    private String description;
    private boolean isCompleted;
}

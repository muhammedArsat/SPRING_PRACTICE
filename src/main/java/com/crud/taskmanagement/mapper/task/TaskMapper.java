package com.crud.taskmanagement.mapper.task;

import com.crud.taskmanagement.dto.task.TaskResponse;
import com.crud.taskmanagement.entity.task.Task;

public class TaskMapper {

    public static TaskResponse toDto(Task task) {
        return TaskResponse.builder().id(task.getId()).title(task.getTitle()).description(task.getDescription())
                .isCompleted(task.isCompleted()).build();
    }
}

package com.crud.taskmanagement.dto.task;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PagedTaskResponse {
    private List<TaskResponse> tasks;
    private long totalTasks;
    private long totalPages;
    private long currentPage;
    private int pageSize;

}

package com.crud.taskmanagement.service;



import com.crud.taskmanagement.dto.task.CreateTaskRequest;
import com.crud.taskmanagement.dto.task.PagedTaskResponse;
import com.crud.taskmanagement.dto.task.TaskResponse;

public interface TaskService {
    
    TaskResponse createTask(CreateTaskRequest request, Long user_id);

    TaskResponse fetchTask(Long id, Long userId);
    
    void deleteTask(Long id, Long userId);

    PagedTaskResponse fetchAllTask(Long userId, int page, int size,String search);
}

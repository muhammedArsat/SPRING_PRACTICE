package com.crud.taskmanagement.service.implementation;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.crud.taskmanagement.dto.task.CreateTaskRequest;
import com.crud.taskmanagement.dto.task.PagedTaskResponse;
import com.crud.taskmanagement.dto.task.TaskResponse;
import com.crud.taskmanagement.entity.task.Task;
import com.crud.taskmanagement.entity.user.User;
import com.crud.taskmanagement.exception.ResourceNotFound;
import com.crud.taskmanagement.exception.UnAuthorizedException;
import com.crud.taskmanagement.mapper.task.TaskMapper;
import com.crud.taskmanagement.repository.task.TaskRepository;
import com.crud.taskmanagement.repository.user.UserRepository;
import com.crud.taskmanagement.service.TaskService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskServiceImp implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Override
    public TaskResponse createTask(CreateTaskRequest request, Long user_id) {

        User user = userRepository.findById(user_id).orElseThrow(() -> new ResourceNotFound("User is not existed"));
        Task task = Task.builder().title(request.getTitle()).description(request.getDescription()).user(user)
                .isCompleted(false)
                .build();

        return TaskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public TaskResponse fetchTask(Long id, Long user_id) {

        Task task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Task is not found"));
        if (task.getUser().getId() != user_id) {
            throw new UnAuthorizedException("User not owner of the task");
        }
        return TaskMapper.toDto(task);
    }

    @Override
    public void deleteTask(Long taskId, Long userId) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new ResourceNotFound("Task is not found"));

        if (task.getUser().getId() != userId) {
            throw new UnAuthorizedException("User is not the owner of the task");
        }

        taskRepository.deleteById(taskId);

    }

    @Override
    public PagedTaskResponse fetchAllTask(Long id, int page, int size, String search) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFound("User is not existed");
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<Task> taskPage;
        if (search == null || search.isBlank()) {
            taskPage = taskRepository.findByUser_id(id, pageable);

        } else {
            taskPage = taskRepository
                    .findByUser_idAndTitleContainingIgnoreCaseOrUser_idAndDescriptionContainingIgnoreCase(id, search,
                            id, search, pageable);
        }
        List<TaskResponse> tasks = taskPage.getContent().stream().map(TaskMapper::toDto).toList();

        return PagedTaskResponse.builder().tasks(tasks).totalTasks(taskPage.getTotalElements())
                .currentPage(taskPage.getNumber()).totalPages(taskPage.getTotalPages()).pageSize(taskPage.getSize())
                .build();
    }

}

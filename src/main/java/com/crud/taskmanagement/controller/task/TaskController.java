package com.crud.taskmanagement.controller.task;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.crud.taskmanagement.dto.ApiResponse;
import com.crud.taskmanagement.dto.task.CreateTaskRequest;
import com.crud.taskmanagement.dto.task.PagedTaskResponse;
import com.crud.taskmanagement.dto.task.TaskResponse;

import com.crud.taskmanagement.service.TaskService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user/tasks")
@RequiredArgsConstructor
public class TaskController {

        private final TaskService taskService;

        @PostMapping("/{user_id}")
        public ResponseEntity<ApiResponse<TaskResponse>> createTask(@RequestBody CreateTaskRequest request,
                        @PathVariable Long user_id) {
                TaskResponse task = taskService.createTask(request, user_id);
                return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<TaskResponse>builder().status(201)
                                .message("Task created successfully").data(task).success(true).build());
        }

        @GetMapping("/{id}")
        public ResponseEntity<ApiResponse<TaskResponse>> fetchTask(@PathVariable Long id,
                        @RequestHeader("user_id") Long userId) {
                TaskResponse task = taskService.fetchTask(id, userId);
                return ResponseEntity.status(HttpStatus.ACCEPTED)
                                .body(ApiResponse.<TaskResponse>builder().status(202).success(true)
                                                .message("Task fetched successfully").data(task).build());
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<ApiResponse<Void>> deleteTask(@PathVariable Long id,
                        @RequestHeader("user_id") Long user_id) {
                taskService.deleteTask(id, user_id);
                return ResponseEntity.status(HttpStatus.ACCEPTED)
                                .body(ApiResponse.<Void>builder().status(202).success(true)
                                                .message("Task deleted successfully").data(null).build());
        }

        @Operation(summary = "Get all tasks", description = "Return List of all tasks assigned to the logged-in user")
        @ApiResponses(value = {
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Task fetched successfully"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Unauthorized"),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error")

        })
        @GetMapping
        public ResponseEntity<ApiResponse<PagedTaskResponse>> fetchAllTasks(@RequestHeader("user_id") Long id,
                        @RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "10") int size,
                        @RequestParam(defaultValue = "") String search) {
                PagedTaskResponse tasks = taskService.fetchAllTask(id, page, size, search);

                return ResponseEntity.status(HttpStatus.ACCEPTED)
                                .body(ApiResponse.<PagedTaskResponse>builder().status(202)
                                                .success(true).message("All Tasks fetched successfully").data(tasks)
                                                .build());
        }

}

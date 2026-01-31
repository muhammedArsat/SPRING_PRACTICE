package com.crud.taskmanagement.repository.task;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.crud.taskmanagement.entity.task.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    Page<Task> findByUser_id(Long id, Pageable pageable);

    Page<Task> findByUser_idAndTitleContainingIgnoreCaseOrUser_idAndDescriptionContainingIgnoreCase(Long id,

            String title, Long userId2, String description, Pageable pageable);
}

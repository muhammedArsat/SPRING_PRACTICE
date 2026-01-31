package com.crud.taskmanagement.dto.user;

import com.crud.taskmanagement.entity.Role;

import lombok.Data;

@Data
public class UpdateUserRequest {
    private String name;
    private String email;
    private Long id;
    private Role role;
}

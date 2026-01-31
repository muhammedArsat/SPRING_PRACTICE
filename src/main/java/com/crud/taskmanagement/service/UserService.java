package com.crud.taskmanagement.service;

import java.util.List;

import com.crud.taskmanagement.dto.user.CreateUserRequest;
import com.crud.taskmanagement.dto.user.UpdateUserRequest;
import com.crud.taskmanagement.dto.user.UserResponse;


public interface UserService {
    
    UserResponse createUser(CreateUserRequest request);

    List<UserResponse> getAllUsers();

    void deleteUser(Long id);

    UserResponse updateUser(UpdateUserRequest request);
}

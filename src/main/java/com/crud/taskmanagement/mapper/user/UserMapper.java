package com.crud.taskmanagement.mapper.user;

import com.crud.taskmanagement.dto.user.UserResponse;
import com.crud.taskmanagement.entity.user.User;

public class UserMapper {

    public static UserResponse toDto(User user) {
        return UserResponse.builder().id(user.getId()).name(user.getName()).email(user.getEmail()).role(user.getRole())
                .build();
    }
}

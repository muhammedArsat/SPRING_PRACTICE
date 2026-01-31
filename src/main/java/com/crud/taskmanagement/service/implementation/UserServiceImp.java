package com.crud.taskmanagement.service.implementation;

import java.util.List;

import com.crud.taskmanagement.exception.BadRequestException;
import org.springframework.stereotype.Service;

import com.crud.taskmanagement.dto.user.CreateUserRequest;
import com.crud.taskmanagement.dto.user.UpdateUserRequest;
import com.crud.taskmanagement.dto.user.UserResponse;
import com.crud.taskmanagement.entity.user.User;
import com.crud.taskmanagement.exception.ResourceNotFound;
import com.crud.taskmanagement.mapper.user.UserMapper;
import com.crud.taskmanagement.repository.user.UserRepository;

import com.crud.taskmanagement.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor    
public class UserServiceImp implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BadRequestException("User already exists with this email");
        }
        User user = User.builder().name(request.getName()).email(request.getEmail()).password(request.getPassword())
                .role(request.getRole()).build();

        return UserMapper.toDto(userRepository.save(user));
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().map(UserMapper::toDto).toList();
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFound("User is not found in this id" + id);
        }
        userRepository.deleteById(id);
    }

   @Override
   public UserResponse updateUser(UpdateUserRequest request) {
    
    if (request.getId() == null) {
        throw new BadRequestException("User id must not be null");
    }

    User user = userRepository.findById((request.getId())).orElseThrow(() -> new ResourceNotFound("User is not existed"));
      
       
      

       user.setRole(request.getRole());
       
       return UserMapper.toDto(userRepository.save(user));

   }

}

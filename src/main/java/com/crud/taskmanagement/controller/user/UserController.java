package com.crud.taskmanagement.controller.user;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crud.taskmanagement.dto.ApiResponse;
import com.crud.taskmanagement.dto.user.CreateUserRequest;
import com.crud.taskmanagement.dto.user.UpdateUserRequest;
import com.crud.taskmanagement.dto.user.UserResponse;

import com.crud.taskmanagement.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/users")
@RequiredArgsConstructor // it is used to create constructor for final variables we don't need to write
                         // manual injection to userService
public class UserController {

    private final UserService userService;

    // function to create a new user
    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@RequestBody CreateUserRequest request) {
        try {
            UserResponse user = userService.createUser(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.<UserResponse>builder()
                            .status(201)
                            .message("User created successfully")
                            .success(true)
                            .data(user).build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.<UserResponse>builder()
                            .status(400)
                            .message("Error: " + e.getMessage())
                            .success(false)
                            .data(null).build());
        }
    }

    /*
     * function to fetch all user List
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUser() {
        try {
            List<UserResponse> users = userService.getAllUsers();
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(ApiResponse.<List<UserResponse>>builder().status(200)
                    .message("All users fetched successfully").data(users).success(true).build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.<List<UserResponse>>builder()
                    .status(400).message("Error: " + "" + e.getMessage()).success(false).data(null).build());
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(ApiResponse.<Void>builder().status(200)
                    .message("User deleted successfully with the id" + " " + id).data(null).success(true).build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.<Void>builder().status(409)
                    .message("Error: " + "" + e.getMessage()).success(false).data(null).build());
        }

    }

    @PutMapping
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(@RequestBody UpdateUserRequest request) {
        UserResponse user = userService.updateUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<UserResponse>builder().status(201)
                .success(true).data(user).message("Updated successfully").build());
    }
}

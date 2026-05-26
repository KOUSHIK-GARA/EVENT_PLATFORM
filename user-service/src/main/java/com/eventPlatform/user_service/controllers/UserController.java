package com.eventPlatform.user_service.controllers;

import com.eventPlatform.user_service.DTOs.APIResponse;
import com.eventPlatform.user_service.DTOs.RegisterRequest;
import com.eventPlatform.user_service.DTOs.UserDTO;
import com.eventPlatform.user_service.services.UserService;
import com.eventPlatform.user_service.utils.UserServiceConstants;
import com.sun.jdi.request.EventRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "api/v1/users/")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;

    @PostMapping("/register")
    public ResponseEntity<APIResponse<UserDTO>> registerUser(@Valid @RequestBody RegisterRequest userInfo){
        UserDTO newUser = this.service.addUser(userInfo);
        APIResponse<UserDTO> response = APIResponse.<UserDTO>builder().success(true).data(newUser).message(UserServiceConstants.USER_CREATED_MSG).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/update-user")
    public ResponseEntity<APIResponse<UserDTO>> modifyUser(@Valid @RequestBody UserDTO userInfo){
        UserDTO updatedUser = this.service.updateUser(userInfo);
        APIResponse<UserDTO> response = APIResponse.<UserDTO>builder().success(true).data(updatedUser).message(UserServiceConstants.USER_UPDATED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<APIResponse<UserDTO>> fetchUserById(@Valid @PathVariable("userId") UUID userId){
        UserDTO user = this.service.getUserById(userId);
        APIResponse<UserDTO> response = APIResponse.<UserDTO>builder().success(true).data(user).message(UserServiceConstants.USER_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<UserDTO>>> fetchUsers(){
        List<UserDTO> users = this.service.getUsers();
        APIResponse<List<UserDTO>> response = APIResponse.<List<UserDTO>>builder().success(true).data(users).message(UserServiceConstants.USERS_FETCHED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<APIResponse<Void>> removeEvent(@Valid @PathVariable("userId") UUID userId){
        this.service.deleteUser(userId);
        APIResponse<Void> response = APIResponse.<Void>builder().success(true).message(UserServiceConstants.USER_DELETED_MSG).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


}

package com.eventPlatform.user_service.services;

import com.eventPlatform.user_service.DTOs.RegisterRequest;
import com.eventPlatform.user_service.DTOs.UserDTO;

import java.util.List;
import java.util.UUID;

public interface UserService {
    public UserDTO addUser(RegisterRequest userInfo);
    public UserDTO updateUser( UserDTO updatedUserInfo);
    public UserDTO getUserById(UUID userId);
    public List<UserDTO> getUsers();
    public void deleteUser(UUID userId);
}

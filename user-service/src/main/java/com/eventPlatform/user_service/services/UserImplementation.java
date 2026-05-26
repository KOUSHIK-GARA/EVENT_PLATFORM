package com.eventPlatform.user_service.services;

import com.eventPlatform.user_service.DTOs.RegisterRequest;
import com.eventPlatform.user_service.DTOs.UserDTO;
import com.eventPlatform.user_service.exceptions.ResourceNotFoundException;
import com.eventPlatform.user_service.models.User;
import com.eventPlatform.user_service.repositories.UserRepository;
import com.eventPlatform.user_service.utils.Helper;
import com.eventPlatform.user_service.utils.UserServiceConstants;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserImplementation implements  UserService {
    private final UserRepository repository;
    private final ModelMapper modelMapper;
    private final Helper helper;

    @Override
    public UserDTO addUser(RegisterRequest userInfo) {
        User user = User.builder().name(userInfo.getName()).age(userInfo.getAge()).username(userInfo.getUsername()).phoneNumber(userInfo.getPhoneNumber()).gender(userInfo.getGender()).build();
        user.setUserId(UUID.randomUUID());
        this.repository.save(user);
        return this.helper.convertToDTO(this.modelMapper, user);
    }

    @Override
    public UserDTO updateUser(UserDTO userInfo) {
        User user = this.repository.findById(userInfo.getUserId()).orElseThrow(() -> new ResourceNotFoundException(UserServiceConstants.USER_UPDATE_ERROR_MSG +" : " + UserServiceConstants.USER_NOT_FOUND));
        user.setName(userInfo.getName());
        user.setGender(userInfo.getGender());
        user.setAge(userInfo.getAge());
        user.setUsername(userInfo.getUsername());
        user.setPhoneNumber(userInfo.getPhoneNumber());
        this.repository.save(user);
        return this.helper.convertToDTO(this.modelMapper, user);
    }

    @Override
    public UserDTO getUserById(UUID userId) {
        User user = this.repository.findById(userId).orElseThrow(() -> new ResourceNotFoundException(UserServiceConstants.USER_FETCH_ERROR_MSG +" : " + UserServiceConstants.USER_NOT_FOUND));
        return this.helper.convertToDTO(this.modelMapper, user);
    }

    @Override
    public List<UserDTO> getUsers() {
        List<User> users = this.repository.findAll();
        return users.stream().map(u -> this.helper.convertToDTO(this.modelMapper,u)).toList();

    }

    @Override
    public void deleteUser(UUID userId) {
        User user = this.repository.findById(userId).orElseThrow(() -> new ResourceNotFoundException(UserServiceConstants.USER_DELETE_ERROR_MSG +" : " + UserServiceConstants.USER_NOT_FOUND));
        this.repository.delete(user);

    }
}

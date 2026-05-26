package com.eventPlatform.user_service.utils;

import com.eventPlatform.user_service.DTOs.UserDTO;
import com.eventPlatform.user_service.models.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;


public class Helper {

    public UserDTO convertToDTO(ModelMapper modelMapper, User user){
        return modelMapper.map(user, UserDTO.class);
    }

    public User convertToEntity(ModelMapper modelMapper,UserDTO userDTO){
        return modelMapper.map(userDTO, User.class);
    }
}

package com.eventPlatform.user_service.DTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    @NotBlank
    private String username;
    @NotBlank
    private String name;
    @NotBlank
    private String gender;
    @NotBlank
    private String password;
    @NotBlank
    private String age;
    @NotBlank
    private String phoneNumber;
}

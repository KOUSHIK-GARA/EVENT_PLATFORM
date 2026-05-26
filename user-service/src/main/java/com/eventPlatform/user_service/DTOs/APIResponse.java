package com.eventPlatform.user_service.DTOs;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class APIResponse<T>{
    private boolean success;
    private T data;
    private String message;
}

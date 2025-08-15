package com.talusko.talusko_security_demo.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserResponse {
    public UserResponse(int id2, String username2, String role) {}
    private Long id;
    private String username;
    private String role = "USER";
}

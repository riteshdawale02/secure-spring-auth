package com.talusko.talusko_security_demo.Dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}

package com.talusko.talusko_security_demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.talusko.talusko_security_demo.Dto.LoginRequest;
import com.talusko.talusko_security_demo.Dto.UserRequest;
import com.talusko.talusko_security_demo.Dto.UserResponse;
import com.talusko.talusko_security_demo.service.UserService;


@RestController
public class UserController {
    

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody UserRequest request) {
    UserResponse createdUser = userService.register(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }
    
    @GetMapping("/welcome")
    public String greet(){
        return "Welcome to talusko";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return userService.verify(request);
    }
}

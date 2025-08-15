package com.talusko.talusko_security_demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.talusko.talusko_security_demo.Dto.LoginRequest;
import com.talusko.talusko_security_demo.Dto.UserRequest;
import com.talusko.talusko_security_demo.Dto.UserResponse;
import com.talusko.talusko_security_demo.Entity.Users;
import com.talusko.talusko_security_demo.repo.UserRepository;


@Service
public class UserService {
    
    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JWTService jwtService;
    
    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    //  =================REGISTER USER =======================\\
    public UserResponse register(UserRequest request){

        Users user = new Users();
        
        user.setUsername(request.getUsername());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRole("USER");
        
        Users savedUser = userRepository.save(user);
        return new UserResponse(savedUser.getId(),savedUser.getUsername(), savedUser.getRole());
    }

//  =================VERIFY USER ======================= \\
    public String verify(LoginRequest loginRequest) {
            // Authenticate using username and password from LoginRequest
            Authentication authentication = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );
            // If authentication successful, generate token
            if (authentication.isAuthenticated()) {
                String token = jwtService.generateToken(loginRequest.getUsername()); 
                return token;
            }
            return "Fail";
        
    }
    
}

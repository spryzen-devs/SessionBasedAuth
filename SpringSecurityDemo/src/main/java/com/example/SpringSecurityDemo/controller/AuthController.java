package com.example.SpringSecurityDemo.controller;

import com.example.SpringSecurityDemo.dto.LoginRequest;
import com.example.SpringSecurityDemo.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class AuthController {
   private final AuthenticationManager manager;
   public AuthController(AuthenticationManager manager, UserService userService) {
        this.manager = manager;
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest){
        Authentication authentication =
                manager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                loginRequest.getUsername(),
                                loginRequest.getPassword()
                        )
                );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return "login success";
    }
}

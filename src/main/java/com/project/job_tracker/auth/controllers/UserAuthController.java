package com.project.job_tracker.auth.controllers;

import com.project.job_tracker.auth.dto.LoginRequest;
import com.project.job_tracker.auth.dto.RegisterRequest;
import com.project.job_tracker.auth.services.UserAuthService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
public class UserAuthController {
    private final UserAuthService userAuthService;

    public UserAuthController(UserAuthService userAuthService){
        this.userAuthService = userAuthService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest){
        return userAuthService.login(loginRequest);
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest registerRequest){
        return userAuthService.register(registerRequest);
    }
}

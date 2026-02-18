package com.project.job_tracker.auth.services;

import com.project.job_tracker.auth.dto.LoginRequest;
import com.project.job_tracker.auth.dto.RegisterRequest;
import com.project.job_tracker.auth.entity.User;
import com.project.job_tracker.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.ArrayList;


@Service
public class UserAuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final Logger logger = LoggerFactory.getLogger(UserAuthService.class);
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserAuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public String register(RegisterRequest registerRequest){
        logger.info("Logger :: {} :: Registering user {}", logger.getClass(), registerRequest.getEmail());


        if((registerRequest.getPassword().isEmpty() || registerRequest.getPassword().isBlank())
                || (registerRequest.getEmail().isEmpty() || registerRequest.getEmail().isBlank())
        ){
            logger.error("Logger:: Email Or Password field empty.{}", registerRequest.getEmail());
            throw new RuntimeException("Email and Password can not be blank");
        }


        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            logger.error("Logger:: User {} already exists.", registerRequest.getEmail());
            throw new RuntimeException("User already exists.");
        }

        User newUser = new User(registerRequest.getEmail(),
                passwordEncoder.encode(registerRequest.getPassword()),
                registerRequest.getRole(),
                LocalDateTime.now(),
                true,
                new ArrayList<>());
        logger.info("Logger :: User Entity: {}", newUser);

        userRepository.save(newUser);

        logger.info("Logger :: User registered successfully .{}", registerRequest.getEmail());

        return "User registered successfully";
    }

    public String login(LoginRequest loginRequest) {
        logger.info("Logger :: {} :: Login for user .{}", logger.getClass(), loginRequest.getEmail());

        if(loginRequest.getEmail().isEmpty() || loginRequest.getEmail().isBlank() ||
        loginRequest.getPassword().isEmpty() || loginRequest.getPassword().isBlank()){
            logger.error("Logger:: Email or Password field empty.{}", loginRequest.getEmail());
            throw new RuntimeException("Email and Password can not be blank");
        }

        if(userRepository.findByEmail(loginRequest.getEmail()) == null){
            logger.error("Logger :: User .{} doesn't exist", loginRequest.getEmail());
        }

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()
                    )
            );
            logger.info("User logged in: .{}",loginRequest.getEmail());
            return jwtService.generateToken(loginRequest.getEmail());

        } catch (BadCredentialsException e) {
            logger.error("User login failed: .{}", e.getMessage());
            throw new RuntimeException("Invalid email or password");
        }
    }
}

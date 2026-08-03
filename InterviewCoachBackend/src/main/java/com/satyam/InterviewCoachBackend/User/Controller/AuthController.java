package com.satyam.InterviewCoachBackend.User.Controller;

import com.satyam.InterviewCoachBackend.User.DTO.LoginRequest;
import com.satyam.InterviewCoachBackend.User.DTO.RegisterRequest;
import com.satyam.InterviewCoachBackend.User.Service.ServiceInterface.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String RegisterRequest(@RequestBody RegisterRequest request) {
        return authService.RegisterRequest(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return authService.LoginRequest(request);
    }
}
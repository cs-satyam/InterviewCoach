package com.satyam.InterviewCoachBackend.Controller;

import com.satyam.InterviewCoachBackend.DTO.LoginRequest;
import com.satyam.InterviewCoachBackend.DTO.RegisterRequest;
import com.satyam.InterviewCoachBackend.Service.ServiceInterface.AuthService;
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
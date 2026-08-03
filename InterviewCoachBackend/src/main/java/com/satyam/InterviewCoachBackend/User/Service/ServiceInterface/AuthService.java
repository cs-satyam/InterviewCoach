package com.satyam.InterviewCoachBackend.User.Service.ServiceInterface;

import com.satyam.InterviewCoachBackend.User.DTO.LoginRequest;
import com.satyam.InterviewCoachBackend.User.DTO.RegisterRequest;

public interface AuthService {
    String RegisterRequest(RegisterRequest request);
    String LoginRequest(LoginRequest request);
}

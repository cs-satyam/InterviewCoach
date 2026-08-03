package com.satyam.InterviewCoachBackend.Service.ServiceInterface;

import com.satyam.InterviewCoachBackend.DTO.LoginRequest;
import com.satyam.InterviewCoachBackend.DTO.RegisterRequest;

public interface AuthService {
    String RegisterRequest(RegisterRequest request);
    String LoginRequest(LoginRequest request);
}

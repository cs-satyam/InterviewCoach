package com.satyam.InterviewCoachBackend.User.Service.ServiceImp;

import com.satyam.InterviewCoachBackend.User.DTO.LoginRequest;
import com.satyam.InterviewCoachBackend.User.DTO.RegisterRequest;
import com.satyam.InterviewCoachBackend.Exception.UserAlreadyExistsException;
import com.satyam.InterviewCoachBackend.Exception.UserNotFoundException;
import com.satyam.InterviewCoachBackend.User.Model.User;
import com.satyam.InterviewCoachBackend.User.Repository.UserRepository;
import com.satyam.InterviewCoachBackend.User.Service.ServiceInterface.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public String RegisterRequest(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("User already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // Use BCrypt later

        userRepository.save(user);

        return "Registration Successful";
    }

    public String LoginRequest(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new UserNotFoundException("User not found"));


        if (user == null) {
            return "User not found";
        }
        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return "Login Successful";
    }


}
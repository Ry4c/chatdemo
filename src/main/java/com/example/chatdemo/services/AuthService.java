package com.example.chatdemo.services;

import com.example.chatdemo.DTO.AuthLoginRequest;
import com.example.chatdemo.DTO.AuthRegisterRequest;
import com.example.chatdemo.DTO.AuthResponse;
import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {
    AuthResponse register(AuthRegisterRequest request);
    AuthResponse login(AuthLoginRequest request, HttpServletRequest httpServletRequest);
}

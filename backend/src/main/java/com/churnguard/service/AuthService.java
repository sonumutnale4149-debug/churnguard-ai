package com.churnguard.service;

import com.churnguard.dto.request.LoginRequest;
import com.churnguard.dto.request.RegisterRequest;
import com.churnguard.dto.response.AuthResponse;
import com.churnguard.dto.response.MessageResponse;

public interface AuthService {

    MessageResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

}
package com.inapmalang.inapmalang_backend.service;

import com.inapmalang.inapmalang_backend.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface AuthService {
    // Register & Login
    AuthResponseDTO register(RegisterRequestDTO request);
    AuthResponseDTO login(AuthRequestDTO request);

    // Profile & Management
    UserProfileResponseDTO getUserProfile(String username);
    void updateProfile(Long userId, UserProfileRequestDTO request);
    void updateUserStatus(Long userId, Boolean status);
    void updateUserVerification(Long userId, Boolean verified);

    // Admin-only: get all users
    List<UserSummaryResponseDTO> getAllUsers();
}
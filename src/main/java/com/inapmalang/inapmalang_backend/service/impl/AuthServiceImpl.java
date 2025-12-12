package com.inapmalang.inapmalang_backend.service.impl;

import com.inapmalang.inapmalang_backend.dto.*;
import com.inapmalang.inapmalang_backend.entity.User;
import com.inapmalang.inapmalang_backend.exception.ResourceNotFoundException;
import com.inapmalang.inapmalang_backend.repository.UserRepository;
import com.inapmalang.inapmalang_backend.security.JwtUtil;
import com.inapmalang.inapmalang_backend.security.UserDetailsImpl;
import com.inapmalang.inapmalang_backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService; // ← Wajib untuk login

    @Override
    public AuthResponseDTO register(RegisterRequestDTO request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User.Role roleEnum;
        try {
            roleEnum = User.Role.valueOf(request.getRole().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid role: " + request.getRole() + ". Use ADMIN, MERCHANT, or CUSTOMER.");
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(roleEnum)
                .email(request.getEmail())
                .phone(request.getPhone())
                .fullName(request.getFullName())
                .status(User.Status.ACTIVE)
                .verified(false)
                .build();

        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());
        return new AuthResponseDTO("User registered successfully", token);
    }

    @Override
    public AuthResponseDTO login(AuthRequestDTO request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String username = userDetails.getUsername();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String token = jwtUtil.generateToken(username, user.getRole().name());
        return new AuthResponseDTO("Login successful", token);
    }

    @Override
    public UserProfileResponseDTO getUserProfile(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return UserProfileResponseDTO.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .phone(user.getPhone())
                .role(user.getRole().name())
                .status(user.getStatus().name())
                .verified(user.getVerified())
                .build();
    }

    @Override
    public void updateProfile(Long userId, UserProfileRequestDTO request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (request.getEmail() != null && !request.getEmail().isEmpty()) {
            if (userRepository.findByEmail(request.getEmail()).isPresent() &&
                    !userRepository.findByEmail(request.getEmail()).get().getId().equals(userId)) {
                throw new RuntimeException("Email already in use by another user");
            }
            user.setEmail(request.getEmail());
        }

        if (request.getFullName() != null) user.setFullName(request.getFullName());
        if (request.getPhone() != null) user.setPhone(request.getPhone());

        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        userRepository.save(user);
    }

    @Override
    public void updateUserStatus(Long userId, Boolean status) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setStatus(status ? User.Status.ACTIVE : User.Status.INACTIVE);
        userRepository.save(user);
    }

    @Override
    public void updateUserVerification(Long userId, Boolean verified) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setVerified(verified);
        userRepository.save(user);
    }

    @Override
    public List<UserSummaryResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> new UserSummaryResponseDTO(
                        user.getId(),
                        user.getUsername(),
                        user.getEmail(),
                        user.getRole().name(),
                        user.getStatus().name(),
                        user.getVerified()
                ))
                .collect(Collectors.toList());
    }
}
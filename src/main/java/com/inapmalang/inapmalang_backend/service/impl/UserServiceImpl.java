//package com.inapmalang.inapmalang_backend.service.impl;
//
//import com.inapmalang.inapmalang_backend.dto.*;
//import com.inapmalang.inapmalang_backend.entity.User;
//import com.inapmalang.inapmalang_backend.repository.UserRepository;
//import com.inapmalang.inapmalang_backend.service.UserService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class UserServiceImpl implements UserService {
//
//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    @Override
//    public RegisterResponseDTO register(RegisterRequestDTO request) {
//        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
//            throw new RuntimeException("Email sudah terdaftar");
//        }
//        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
//            throw new RuntimeException("Username sudah terdaftar");
//        }
//
//        User.Role roleEnum;
//        String roleInput = request.getRole().toUpperCase();
//        try {
//            roleEnum = User.Role.valueOf(roleInput);
//        } catch (IllegalArgumentException e) {
//            throw new RuntimeException("Role tidak valid. Gunakan ADMIN, MERCHANT, atau CUSTOMER.");
//        }
//
//        User user = User.builder()
//                .username(request.getUsername())
//                .password(passwordEncoder.encode(request.getPassword()))
//                .role(roleEnum)
//                .email(request.getEmail())
//                .phone(request.getPhone())
//                .fullName(request.getFullName())
//                .status(User.Status.ACTIVE) // Default: ACTIVE
//                .verified(false) // Default: belum terverifikasi
//                .build();
//
//        userRepository.save(user);
//
//        return new RegisterResponseDTO("Registrasi berhasil");
//    }
//
//    @Override
//    public LoginResponseDTO login(LoginRequestDTO request) {
//        return null;
//    }
//
//    @Override
//    public void updateUserStatus(Long userId, Boolean status) {
//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));
//
//        user.setStatus(status ? User.Status.ACTIVE : User.Status.INACTIVE);
//        userRepository.save(user);
//    }
//
//    @Override
//    public void updateUserVerification(Long userId, Boolean verified) {
//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));
//
//        user.setVerified(verified);
//        userRepository.save(user);
//    }
//
//    @Override
//    public UserProfileResponseDTO getUserProfile(String username) {
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));
//
//        return UserProfileResponseDTO.builder()
//                .username(user.getUsername())
//                .email(user.getEmail())
//                .fullName(user.getFullName())
//                .phone(user.getPhone())
//                .role(user.getRole().name())
//                .status(user.getStatus().name())
//                .verified(user.getVerified())
//                .build();
//    }
//
//    @Override
//    public void updateProfile(Long userId, UserProfileRequestDTO request) {
//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));
//
//        if (request.getEmail() != null) user.setEmail(request.getEmail());
//        if (request.getFullName() != null) user.setFullName(request.getFullName());
//        if (request.getPhone() != null) user.setPhone(request.getPhone());
//        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
//            user.setPassword(passwordEncoder.encode(request.getPassword()));
//        }
//
//        userRepository.save(user);
//    }
//
//    @Override
//    public User findUserByUsername(String username) {
//        return userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));
//    }
//}

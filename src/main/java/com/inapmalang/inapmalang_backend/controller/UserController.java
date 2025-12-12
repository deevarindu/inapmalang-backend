//package com.inapmalang.inapmalang_backend.controller;
//
//import com.inapmalang.inapmalang_backend.dto.*;
//import com.inapmalang.inapmalang_backend.entity.User;
//import com.inapmalang.inapmalang_backend.service.UserService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.security.Principal;
//
//@RestController
//@RequestMapping("/api/user")
//public class UserController {
//
//    private final UserService userService;
//
//    public UserController(UserService userService) {
//        this.userService = userService;
//    }
//
//    @PostMapping("/register")
//    public ResponseEntity<RegisterResponseDTO> register(@RequestBody RegisterRequestDTO request) {
//        RegisterResponseDTO response = userService.register(request);
//        return ResponseEntity.ok(response);
//    }
//
//    @PostMapping("/login")
//    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
//        LoginResponseDTO response = userService.login(request);
//        return ResponseEntity.ok(response);
//    }
//
//    @GetMapping("/profil")
//    public ResponseEntity<UserProfileResponseDTO> getProfile(Principal principal) {
//        String username = principal.getName(); // dapatkan username dari token
//        UserProfileResponseDTO profile = userService.getUserProfile(username);
//        return ResponseEntity.ok(profile);
//    }
//
//    @PutMapping("/profil")
//    public ResponseEntity<String> updateProfile(@RequestBody UserProfileRequestDTO request, Principal principal) {
//        String username = principal.getName();
//        User user = userService.findUserByUsername(username);
//        userService.updateProfile(user.getId(), request);
//        return ResponseEntity.ok("Profil berhasil diperbarui");
//    }
//}

package com.inapmalang.inapmalang_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequestDTO {
    private String username;
    private String password;
    private String email;
    private String phone;
    private String fullName;
    private String role; // "ADMIN", "MERCHANT", atau "CUSTOMER"
}

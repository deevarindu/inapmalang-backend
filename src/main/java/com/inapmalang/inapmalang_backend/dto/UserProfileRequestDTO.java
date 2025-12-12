package com.inapmalang.inapmalang_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileRequestDTO {

    @Email(message = "Format email tidak valid")
    private String email;

    private String fullName;

    @Pattern(
            regexp = "^\\+?[0-9]{10,15}$",
            message = "Nomor telepon tidak valid. Gunakan format: +6281234567890"
    )
    private String phone;

    private String password;
}
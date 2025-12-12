package com.inapmalang.inapmalang_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfileResponseDTO {
    private String username;
    private String email;
    private String fullName;
    private String phone;
    private String role;
    private String status;
    private Boolean verified;
}

package com.inapmalang.inapmalang_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserSummaryResponseDTO {
    private Long id;
    private String username;
    private String email;
    private String role;
    private String status;
    private Boolean verified;
}
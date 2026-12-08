package com.zosh.job.DTOs;

import com.zosh.job.Domain.UserRole;
import com.zosh.job.Domain.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private String phone;
    private UserRole role;
    private UserStatus status;
}

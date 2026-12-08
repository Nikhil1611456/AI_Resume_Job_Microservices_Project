package com.jobPortal.job_portal_userServcie.PayLoad;

import com.zosh.job.DTOs.UserResponse;
import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private String title;
    private String message;
    private UserResponse user;
}

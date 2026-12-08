package com.jobPortal.job_portal_userServcie.PayLoad;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {

    @Email(message = "Enter Valid Email")
    @NotBlank(message = "Email should not be Blank")
    private String email;
    @NotBlank(message = "Password is mandatory")
    private String password;
}

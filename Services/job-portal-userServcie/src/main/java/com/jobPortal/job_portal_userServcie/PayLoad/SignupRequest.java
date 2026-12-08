package com.jobPortal.job_portal_userServcie.PayLoad;

import com.zosh.job.Domain.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SignupRequest {
    @NotBlank(message = "Full Name should not be blank")
    private String fullname;

    @Email(message = "Enter Valid Email")
    @NotBlank(message = "Email should not be Blank")
    private String email;

    @NotBlank(message = "Password is mandatory")
    private String password;

    @NotNull(message = "Role is Mandatory")
    private UserRole role;
    @NotNull(message = "Phone Number is Mandatory")
    private String phoneNumber;
}

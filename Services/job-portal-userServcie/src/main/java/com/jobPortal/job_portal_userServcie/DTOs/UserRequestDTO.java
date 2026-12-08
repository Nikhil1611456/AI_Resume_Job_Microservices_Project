package com.jobPortal.job_portal_userServcie.DTOs;

import lombok.Data;

@Data
public class UserRequestDTO {
    private String email;
    private String fullName;
    private String profilePicture;
    private String phoneNumber;


}

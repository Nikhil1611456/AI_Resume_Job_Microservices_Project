package com.jobPortal.job_portal_userServcie.Interface;

import com.jobPortal.job_portal_userServcie.Entity.UserEntity;
import com.jobPortal.job_portal_userServcie.DTOs.UserRequestDTO;
import com.zosh.job.DTOs.UserResponse;

import java.util.List;

public interface UserService {
    UserEntity getUserByEmail(String email);
    UserEntity getUserById(Long id);
    List<UserEntity> getAllUsers();
    UserResponse updateProfile(String email, UserRequestDTO req);
    // Admin Action
    UserResponse suspendUser(String email);
    UserResponse activateUser(String email);
    UserResponse deleteUser(String email);
}

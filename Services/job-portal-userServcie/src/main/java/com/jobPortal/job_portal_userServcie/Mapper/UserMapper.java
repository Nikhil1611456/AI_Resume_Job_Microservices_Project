package com.jobPortal.job_portal_userServcie.Mapper;

import com.jobPortal.job_portal_userServcie.Entity.UserEntity;
import com.zosh.job.DTOs.UserResponse;

public class UserMapper {

    public static UserResponse map(UserEntity userEntity) {
        UserResponse userResponse = new UserResponse();
        userResponse.setId(userEntity.getId());
        userResponse.setRole(userEntity.getRole());
        userResponse.setEmail(userEntity.getEmail());
        userResponse.setUsername(userEntity.getFullName());
        return userResponse;
    }
}

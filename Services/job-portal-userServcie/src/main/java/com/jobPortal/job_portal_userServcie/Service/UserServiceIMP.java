package com.jobPortal.job_portal_userServcie.Service;

import com.jobPortal.job_portal_userServcie.Entity.UserEntity;
import com.jobPortal.job_portal_userServcie.Interface.UserService;
import com.jobPortal.job_portal_userServcie.DTOs.UserRequestDTO;
import com.jobPortal.job_portal_userServcie.Mapper.UserMapper;
import com.jobPortal.job_portal_userServcie.Repository.UserRepository;
import com.zosh.job.DTOs.UserResponse;
import com.zosh.job.Domain.UserStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceIMP implements UserService {

    private final UserRepository  userRepository;

    @Override
    public UserEntity getUserByEmail(String email) {
        UserEntity user=userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("Email not found"));
        return user;
    }

    @Override
    public UserEntity getUserById(Long id) {
       return userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));


    }

    @Override
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public UserResponse updateProfile(String email, UserRequestDTO req) {
        UserEntity user=userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("Email not found"));
        if(req.getFullName()!=null){
            user.setFullName(req.getFullName());
        }
        if(req.getProfilePicture()!=null){
            user.setProfilePicture(req.getProfilePicture());
        }
        if(req.getPhoneNumber()!=null){
            user.setProfilePicture(req.getPhoneNumber());
        }
        return UserMapper.map(userRepository.save(user));
    }

    @Override
    public UserResponse suspendUser(String email) {
        UserEntity user=userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("Email not found"));
        user.setStatus(UserStatus.SUSPENDED);

        return UserMapper.map(userRepository.save(user));
    }

    @Override
    public UserResponse activateUser(String email) {
        UserEntity user=userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("Email not found"));
        user.setStatus(UserStatus.ACTIVE);
        return UserMapper.map(userRepository.save(user));
    }

    @Override
    public UserResponse deleteUser(String email) {
        UserEntity user=userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("Email not found"));
        user.setStatus(UserStatus.DELETED);
        return UserMapper.map(userRepository.save(user));
    }
}

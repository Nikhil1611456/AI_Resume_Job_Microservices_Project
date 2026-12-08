package com.jobPortal.job_portal_userServcie.Service;


import com.jobPortal.job_portal_userServcie.Config.JwtProvider;
import com.jobPortal.job_portal_userServcie.Entity.UserEntity;
import com.jobPortal.job_portal_userServcie.GlobalExceptions.EmailFoundException;
import com.jobPortal.job_portal_userServcie.Interface.AuthService;
import com.jobPortal.job_portal_userServcie.Mapper.UserMapper;
import com.jobPortal.job_portal_userServcie.PayLoad.AuthResponse;
import com.jobPortal.job_portal_userServcie.PayLoad.LoginRequest;
import com.jobPortal.job_portal_userServcie.PayLoad.SignupRequest;
import com.jobPortal.job_portal_userServcie.Repository.UserRepository;
import com.zosh.job.Domain.UserStatus;

import io.jsonwebtoken.Jwts;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImp implements AuthService {


    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    @Override
    public AuthResponse signUp(SignupRequest request) {
        if(userRepository.existsByEmail(request.getEmail())){
                        throw new EmailFoundException("Email already exist " + request.getEmail());
        }
        UserEntity userEntity = UserEntity.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullname())
                .role(request.getRole())
                .phone(request.getPhoneNumber())
                .lastLoginDate(LocalDateTime.now())
                .status(UserStatus.ACTIVE)
                .build();
        UserEntity savedUserEntity = userRepository.save(userEntity);
        Authentication authentication = new UsernamePasswordAuthenticationToken(userEntity, savedUserEntity.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtProvider.generateJwtToken(authentication, savedUserEntity.getId());
        AuthResponse authResponse = new AuthResponse();
        authResponse.setTitle("Welcome "+request.getFullname());
        authResponse.setMessage("Registered Successfully");
        authResponse.setToken(jwt);
        authResponse.setUser(UserMapper.map(savedUserEntity));
        return authResponse;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        // Calling our private authenticate method
        Authentication authentication =
                authenticate(request.getEmail(), request.getPassword());

        // Fetch user from database
        UserEntity user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // Generate JWT
        String jwt = jwtProvider.generateJwtToken(
                authentication, user.getId());

        user.setLastLoginDate(LocalDateTime.now());
        userRepository.save(user);

        AuthResponse response = new AuthResponse();
        response.setToken(jwt);
        response.setMessage("Login Successful");
        response.setTitle("Welcome " + user.getFullName());
        response.setUser(UserMapper.map(user));

        return response;
    }

    private Authentication authenticate(String email, String password) {

        return authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );
    }
}

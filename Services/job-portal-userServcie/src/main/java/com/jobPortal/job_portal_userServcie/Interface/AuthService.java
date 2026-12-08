package com.jobPortal.job_portal_userServcie.Interface;

import com.jobPortal.job_portal_userServcie.PayLoad.AuthResponse;
import com.jobPortal.job_portal_userServcie.PayLoad.LoginRequest;
import com.jobPortal.job_portal_userServcie.PayLoad.SignupRequest;

public interface AuthService {
    AuthResponse signUp(SignupRequest request);
    AuthResponse login(LoginRequest request);
}

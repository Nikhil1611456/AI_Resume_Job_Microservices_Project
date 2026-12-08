package com.jobPortal.job_portal_userServcie.Controller;

import com.jobPortal.job_portal_userServcie.Interface.AuthService;
import com.jobPortal.job_portal_userServcie.PayLoad.AuthResponse;
import com.jobPortal.job_portal_userServcie.PayLoad.LoginRequest;
import com.jobPortal.job_portal_userServcie.PayLoad.SignupRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@RequestBody @Valid SignupRequest request) {
        return ResponseEntity.ok(authService.signUp(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}

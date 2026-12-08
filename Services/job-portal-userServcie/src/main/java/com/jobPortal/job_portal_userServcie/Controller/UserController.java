package com.jobPortal.job_portal_userServcie.Controller;

import com.jobPortal.job_portal_userServcie.DTOs.UserRequestDTO;
import com.jobPortal.job_portal_userServcie.Entity.UserEntity;
import com.jobPortal.job_portal_userServcie.Interface.UserService;
import com.jobPortal.job_portal_userServcie.Mapper.UserMapper;
import com.zosh.job.DTOs.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserResponse> getProfile(@RequestHeader("X-User-Email")String email){
        UserEntity user=userService.getUserByEmail(email);
        return ResponseEntity.ok(UserMapper.map(user));
    }

    @PutMapping("/profile")
    public ResponseEntity<UserResponse> updateProfile(@RequestHeader("X-User-Email")String email,
                                                      @RequestBody @Valid UserRequestDTO userRequestDTO){
        UserResponse user=userService.updateProfile(email,userRequestDTO);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getProfileByUserID(@PathVariable Long userId){
        UserEntity user=userService.getUserById(userId);
        return ResponseEntity.ok(UserMapper.map(user));
    }

    @GetMapping("/list")
    public ResponseEntity<List<UserResponse>> getListUserID(){
        List<UserEntity> user=userService.getAllUsers();
        return ResponseEntity.ok(user.stream().map(UserMapper::map).toList());
    }

}

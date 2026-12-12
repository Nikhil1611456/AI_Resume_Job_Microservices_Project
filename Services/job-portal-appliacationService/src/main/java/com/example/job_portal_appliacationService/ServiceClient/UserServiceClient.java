package com.example.job_portal_appliacationService.ServiceClient;

import com.zosh.job.CommonConfigs.FeignClientConfig;
import com.zosh.job.DTOs.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(
        name = "job-portal-userService",
        configuration = FeignClientConfig.class
)
public interface UserServiceClient {


    @GetMapping("api/user/{id}")
    UserResponse getUserID(Long candidateId);
}

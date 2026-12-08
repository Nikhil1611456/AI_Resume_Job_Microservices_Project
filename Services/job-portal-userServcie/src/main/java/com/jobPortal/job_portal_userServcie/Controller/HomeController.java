package com.jobPortal.job_portal_userServcie.Controller;

import com.zosh.job.Domain.UserRole;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping
    public String HomeControllers() {
        return "HomeController---"+ UserRole.ROLE_admin;
    }
}


package com.example.job_portal_appliacationService.CreatUserContext;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;
import org.springframework.web.server.ResponseStatusException;

@Component
@RequestScope
@RequiredArgsConstructor
public class UserContext {


    private final HttpServletRequest request;

    public Long getUserId() {

        String userId = request.getHeader("X-USER-ID");

        if (userId == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "User ID missing"
            );
        }

        return Long.valueOf(userId);
    }

    public String getUsername() {
        return request.getHeader("X-USER-NAME");
    }

    public String getRole() {
        return request.getHeader("X-USER-ROLE");
    }
}

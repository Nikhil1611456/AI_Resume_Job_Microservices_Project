package com.example.job_portal_ApiGateway.Configurations;

import com.example.job_portal_ApiGateway.JWT.JwtConstant;
import com.example.job_portal_ApiGateway.JWT.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.function.*;

@Configuration
@RequiredArgsConstructor
public class RoutConfig {

        private  final JwtUtil jwtUtil;


        @Bean
        public RouterFunction<ServerResponse> authRoutes(){
            return GatewayRouterFunctions.route("auth-routes")
                    .route(RequestPredicates.path("/auth/**"), HandlerFunctions.https())
                    .filter(LoadBalancerFilterFunctions.lb("job-portal-userService")).build();
        }

    @Bean
    public RouterFunction<ServerResponse> userRoutes(){
        return GatewayRouterFunctions.route("user-routes")
                .route(RequestPredicates.path("/api/user/**"), HandlerFunctions.https())
                .filter(LoadBalancerFilterFunctions.lb("job-portal-userService"))
                .before(this::jwtAuthFilter)
                .build();
    }


        //Admin Routes
        @Bean
        public RouterFunction<ServerResponse> adminRoutes(){
            return GatewayRouterFunctions.route("admin-routes")
                    .route(RequestPredicates.path("/api/admin/**"), HandlerFunctions.https())
                    .filter(LoadBalancerFilterFunctions.lb("job-portal-userService"))
                    .before(this::jwtAuthFilter)
                    .before(request->requireRole(request,"ROLE_ADMIN"))
                    .build();
        }

    private ServerRequest requireRole(ServerRequest request, String roleAdmin) {
            String roles=request.headers().firstHeader("X-USER-ROLE");
            if(roles==null || !roles.contains(roleAdmin)){
                throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Access Denied");
            }
            return request;
    }

    //company Routes
        @Bean
        public RouterFunction<ServerResponse> companyRoutes(){
            return GatewayRouterFunctions.route("company-routes")
                    .route(RequestPredicates.path("/api/company/**"), HandlerFunctions.https())
                    .filter(LoadBalancerFilterFunctions.lb("job-portal-CompanyService"))
//                    .before(this::jwtAuthFilter)
                    .build();
        }

        //resume Routes
        @Bean
        public RouterFunction<ServerResponse> resumeRoutes(){
            return GatewayRouterFunctions.route("resume-routes")
                    .route(RequestPredicates.path("/api/resume/**"), HandlerFunctions.https())
                    .filter(LoadBalancerFilterFunctions.lb("job-portal-resumeService"))
                    .before(this::jwtAuthFilter)
                    .build();
        }

        // Job Routes
        @Bean
        public RouterFunction<ServerResponse> jobRoutes(){
            return GatewayRouterFunctions.route("job-routes")
                    .route(RequestPredicates.path("/api/jobs/**"), HandlerFunctions.https())
                    .filter(LoadBalancerFilterFunctions.lb("jobPortal-job-service"))
//                    .before(this::jwtAuthFilter)
                    .build();
        }

        // Application Routes
        @Bean
        public RouterFunction<ServerResponse> applicationRoutes(){
            return GatewayRouterFunctions.route("application-routes")
                    .route(RequestPredicates.path("/api/application/**"), HandlerFunctions.https())
                    .filter(LoadBalancerFilterFunctions.lb("job-portal-applicationService"))
                    .before(this::jwtAuthFilter)
                    .build();
        }

        // JobPreference Routes
        @Bean
        public RouterFunction<ServerResponse> jobPreferenceRoutes(){
            return GatewayRouterFunctions.route("Job-Preference-routes")
                    .route(RequestPredicates.path("/api/jobPreference/**"), HandlerFunctions.https())
                    .filter(LoadBalancerFilterFunctions.lb("job-portal-JobPreferenceService"))
                    .before(this::jwtAuthFilter)
                    .build();
        }

        //Jwt filter
        private ServerRequest jwtAuthFilter(ServerRequest request) {
            String authHeader=request.headers().firstHeader(JwtConstant.JWT_HEADER_NAME);
            if(authHeader==null || !authHeader.startsWith(JwtConstant.JWT_TOKEN_PREFIX)) {
                System.out.println("❌ Invalid Authorization Header format");
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid Authorization Header format. Expected 'Bearer <token>'");
            }
            String token =authHeader.substring(JwtConstant.JWT_TOKEN_PREFIX.length());
            if(!jwtUtil.validateToken(token)){
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid Authorization Header format. Expected 'Bearer <token>'");
            }
            String  userName= jwtUtil.extractUsername(token);
            String userId=jwtUtil.extractId(token);
            String authorities=jwtUtil.extractAuthorities(token);
            return ServerRequest.from(request)
                    .header("X-USER-ID",userId)
                    .header("X-USER-NAME",userName)
                    .header("X-USER-ROLE",authorities)
                    .build();
        }
}

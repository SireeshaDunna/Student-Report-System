package com.klef.fsd.hack.Controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class PortalAccess implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new HandlerInterceptor() {
            @Override
            public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
                if (request.getMethod().equals("OPTIONS")) return true;
                PortalSession user = PortalSession.current(request);
                user.require(user.role().equals("Admin"));
                return true;
            }
        }).addPathPatterns("/addfaculty", "/deletefaculty", "/viewallfaculties", "/viewallstudents",
                "/deletestudent", "/studentcount", "/facultycount", "/viewall");
    }
}

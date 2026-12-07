package com.klef.fsd.hack.Controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

record PortalSession(String role, Long studentId) implements java.io.Serializable {
    static void login(HttpServletRequest request, String role, Long studentId) {
        HttpSession old = request.getSession(false);
        if (old != null) old.invalidate();
        request.getSession().setAttribute("portalUser", new PortalSession(role, studentId));
    }
    static PortalSession current(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || !(session.getAttribute("portalUser") instanceof PortalSession user))
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        return user;
    }
    void require(boolean allowed) {
        if (!allowed) throw new ResponseStatusException(HttpStatus.FORBIDDEN);
    }
}

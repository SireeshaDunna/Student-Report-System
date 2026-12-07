package com.klef.fsd.hack.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.fsd.hack.Model.Faculty;
import com.klef.fsd.hack.Service.FacultyService;

@RestController
@RequestMapping
@CrossOrigin("*")
public class FacultyController {

    @Autowired
    private FacultyService facultyService;

    @PostMapping("/checkfacultylogin")
    public ResponseEntity<?> checkfacultylogin(jakarta.servlet.http.HttpServletRequest request, @RequestBody Faculty faculty) {
        try {
            Faculty f = facultyService.checkfacultylogin(faculty.getUsername(), faculty.getPassword());
            if (f != null) {
                PortalSession.login(request, "Faculty", null);
                return ResponseEntity.ok(f); // if login is successful
            } else {
                return ResponseEntity.status(401).body("Invalid Username or Password"); // if login fails
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Login failed: " + e.getMessage());
        }
    }
}

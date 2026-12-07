package com.klef.fsd.hack.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.klef.fsd.hack.Service.AdminService;
import com.klef.fsd.hack.Model.*;
import java.util.List;

@RestController
@RequestMapping
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/checkadminlogin")
    public ResponseEntity<?> checkadminlogin(jakarta.servlet.http.HttpServletRequest request, @RequestBody Admin admin) {
        try {
            Admin a = adminService.checkadminlogin(admin.getUsername(), admin.getPassword());
            if (a != null) {
                PortalSession.login(request, "Admin", null);
                return ResponseEntity.ok(a);
            } else {
                return ResponseEntity.status(401).body("Invalid Username or Password");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Login failed: " + e.getMessage());
        }
    }

    @PostMapping("/addfaculty")
    public ResponseEntity<String> addfaculty(@RequestBody Faculty faculty) {
        try {
            String output = adminService.addfaculty(faculty);
            return ResponseEntity.ok(output);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to Add Faculty... !!");
        }
    }

    @DeleteMapping("/deletefaculty")
    public ResponseEntity<String> deletefaculty(@RequestParam int fid) {
        try {
            String output = adminService.deletefaculty(fid);
            return ResponseEntity.ok(output);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to Delete Faculty ... !!");
        }
    }

    @GetMapping("/viewallfaculties")
    public ResponseEntity<List<Faculty>> viewallfaculties() {
        return ResponseEntity.ok(adminService.displayfaculties());
    }

    @GetMapping("/viewallstudents")
    public ResponseEntity<List<Student>> viewallstudents() {
        return ResponseEntity.ok(adminService.displaystudents());
    }

    @DeleteMapping("/deletestudent")
    public ResponseEntity<String> deletestudent(@RequestParam int sid) {
        try {
            String output = adminService.deletestudent(sid);
            return ResponseEntity.ok(output);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to Delete Student ... !!");
        }
    }

    @GetMapping("/studentcount")
    public ResponseEntity<Long> getStudentCount() {
        return ResponseEntity.ok(adminService.displaystudentcount());
    }

    @GetMapping("/facultycount")
    public ResponseEntity<Long> getFacultyCount() {
        return ResponseEntity.ok(adminService.displayfacultycount());
    }
}
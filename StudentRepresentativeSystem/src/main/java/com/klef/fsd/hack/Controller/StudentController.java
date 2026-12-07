package com.klef.fsd.hack.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.klef.fsd.hack.Model.Student;
import com.klef.fsd.hack.Service.*;

@RestController
@RequestMapping
@CrossOrigin("*")
public class StudentController {
	
	@Autowired
	public StudentService studentService;
	
	@GetMapping("/")
	public String home() {
		return "FSAD HACKATHON";
	}
	
	@PostMapping("/registration")
	public ResponseEntity<String> studentregistration(@RequestBody Student student){
		try {
			String output = studentService.studentregistration(student);
			return ResponseEntity.ok(output);
		}
		catch(Exception e) {
			return ResponseEntity.status(500).body("Student Registration Failed ...");
		}
	}
	
	 @PostMapping
	    public ResponseEntity<String> addStudent(@RequestBody Student student) {
	        try {
	            studentService.save(student);
	            return ResponseEntity.status(HttpStatus.CREATED).body("Student added successfully");
	        } catch (Exception e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                                 .body("Error adding student: " + e.getMessage());
	        }
	    }

	
	@PostMapping("/checkstudentlogin")
	   public ResponseEntity<?> checkstudentlogin(jakarta.servlet.http.HttpServletRequest request, @RequestBody Student student)
	   {
	       try 
	       {
	           Student s = studentService.checkstudentlogin(student.getUsername(), student.getPassword());

	           if (s!=null) 
	           {
	               PortalSession.login(request, "Student", s.getId());
                return ResponseEntity.ok(s); // if login is successful
	           } 
	           else {
	        	    throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
	        	}
	       } 
	       catch (Exception e) 
	       {
	           return ResponseEntity.status(500).body("Login failed: " + e.getMessage());
	       }
	   }
	
	@PutMapping("/updateprofile")
	   public ResponseEntity<String> studentupdateprofile(jakarta.servlet.http.HttpServletRequest request, @RequestBody Student student)
	   {
           PortalSession user = PortalSession.current(request);
           user.require(user.role().equals("Student") && user.studentId().equals(student.getId()));
           try
	 	   {
	 		  
	 		  String output = studentService.studentupdateprofile(student);
	 		  return ResponseEntity.ok(output);
	 	   }
	 	   catch(Exception e)
	 	   {
	 		    System.out.println(e.getMessage());
	 		    return ResponseEntity.status(500).body("Failed to Update Student ... !!"); 
	 	   }
	   }
	
	@GetMapping("/viewall")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }
}

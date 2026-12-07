package com.klef.fsd.hack.Service;

import java.util.List;

import com.klef.fsd.hack.Model.Student;

public interface StudentService {

    String studentregistration(Student student);

    Student checkstudentlogin(String sname, String spass);

    String studentupdateprofile(Student student);

    Student getStudentById(int sid);
    
    List<Student> getAllStudents();

	void save(Student student);
}

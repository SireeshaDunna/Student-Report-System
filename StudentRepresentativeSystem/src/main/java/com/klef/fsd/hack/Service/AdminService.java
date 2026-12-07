package com.klef.fsd.hack.Service;

import java.util.List;
import com.klef.fsd.hack.Model.Admin;
import com.klef.fsd.hack.Model.Student;
import com.klef.fsd.hack.Model.Faculty;

public interface AdminService {
    Admin checkadminlogin(String username, String password);

    String addfaculty(Faculty faculty);
    List<Faculty> displayfaculties();
    String deletefaculty(int fid);

    List<Student> displaystudents();
    String deletestudent(int sid);

    long displaystudentcount();
    long displayfacultycount();
    long displayeventcount();
}
package com.klef.fsd.hack.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsd.hack.Model.Admin;
import com.klef.fsd.hack.Model.Faculty;
import com.klef.fsd.hack.Model.Student;
import com.klef.fsd.hack.Repository.AdminRepository;
import com.klef.fsd.hack.Repository.FacultyRepository;
import com.klef.fsd.hack.Repository.StudentRepository;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private FacultyRepository facultyRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Admin checkadminlogin(String username, String password) {
        return adminRepository.findByUsernameAndPassword(username, password);
    }

    @Override
    public String addfaculty(Faculty faculty) {
        facultyRepository.save(faculty);
        return "Faculty Added Successfully";
    }

    @Override
    public List<Faculty> displayfaculties() {
        return facultyRepository.findAll();
    }

    @Override
    public String deletefaculty(int fid) {
        Optional<Faculty> faculty = facultyRepository.findById(fid);
        if (faculty.isPresent()) {
            facultyRepository.deleteById(fid);
            return "Faculty Deleted Successfully";
        } else {
            return "Faculty ID Not Found";
        }
    }

    @Override
    public List<Student> displaystudents() {
        return studentRepository.findAll();
    }

    @Override
    public String deletestudent(int sid) {
        Optional<Student> student = studentRepository.findById((long) sid);
        if (student.isPresent()) {
            studentRepository.deleteById((long) sid);
            return "Student Deleted Successfully";
        } else {
            return "Student ID Not Found";
        }
    }

    @Override
    public long displaystudentcount() {
        return studentRepository.count();
    }

    @Override
    public long displayfacultycount() {
        return facultyRepository.facultycount();
    }

    @Override
    public long displayeventcount() {
        // To be implemented
        return 0;
    }
}
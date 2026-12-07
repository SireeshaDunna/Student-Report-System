package com.klef.fsd.hack.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsd.hack.Model.Student;
import com.klef.fsd.hack.Repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @jakarta.persistence.PersistenceContext
    private jakarta.persistence.EntityManager entityManager;

    @Override
    @org.springframework.transaction.annotation.Transactional
    public String studentregistration(Student student) {
        entityManager.persist(student);
        return "Student Registered Successfully";
    }

    @Override
    public Student checkstudentlogin(String sname, String spass) {
        return studentRepository.findByUsernameAndPassword(sname, spass);
    }

    @Override
    public String studentupdateprofile(Student student) {
        Optional<Student> optionalStudent = studentRepository.findById(student.getId());
        String msg;

        if (optionalStudent.isPresent()) {
            Student existing = optionalStudent.get();

            existing.setUsername(student.getUsername());
            existing.setPassword(student.getPassword());
            existing.setSroll(student.getSroll());
            existing.setSbranch(student.getSbranch());
            existing.setSyear(student.getSyear());
            existing.setScontact(student.getScontact());
            existing.setSemail(student.getSemail());

            studentRepository.save(existing); // Save updated object

            msg = "Student Profile Updated Successfully";
        } else {
            msg = "Student ID Not Found to Update";
        }

        return msg;
    }

    @Override
    public Student getStudentById(int sid) {
        return studentRepository.findById((long) sid).orElse(null);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

	@Override
	public void save(Student student) {
		// TODO Auto-generated method stub
		
	}
}

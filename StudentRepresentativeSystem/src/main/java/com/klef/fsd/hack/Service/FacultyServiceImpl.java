package com.klef.fsd.hack.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsd.hack.Model.Faculty;
import com.klef.fsd.hack.Repository.FacultyRepository;

@Service
public class FacultyServiceImpl implements FacultyService {

    @Autowired
    private FacultyRepository facultyRepository;

    @Override
    public Faculty checkfacultylogin(String username, String password) {
        return facultyRepository.findByUsernameAndPassword(username, password);
    }
}

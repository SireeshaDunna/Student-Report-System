package com.klef.fsd.hack.Repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.klef.fsd.hack.Model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    
    @Query("select count(s) from Student s")
    long studentcount();

	Student findByUsernameAndPassword(String username, String password);



	
}

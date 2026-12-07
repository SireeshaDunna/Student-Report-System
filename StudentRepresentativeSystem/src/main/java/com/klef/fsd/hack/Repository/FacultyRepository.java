package com.klef.fsd.hack.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.klef.fsd.hack.Model.Faculty;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Integer> {

    public Faculty findByUsernameAndPassword(String username, String password);

    @Query("select count(f) from Faculty f")
    public long facultycount();
}

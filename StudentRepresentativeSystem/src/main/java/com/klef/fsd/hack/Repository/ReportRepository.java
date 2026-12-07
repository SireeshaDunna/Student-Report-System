package com.klef.fsd.hack.Repository;

import com.klef.fsd.hack.Model.Report;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findByStudentIdOrderByIdDesc(long studentId);
    List<Report> findAllByOrderByIdDesc();
}

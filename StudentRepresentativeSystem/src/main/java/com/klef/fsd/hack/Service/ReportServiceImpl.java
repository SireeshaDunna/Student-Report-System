package com.klef.fsd.hack.Service;

import com.klef.fsd.hack.Model.Report;
import com.klef.fsd.hack.Repository.ReportRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ReportServiceImpl implements ReportService {
    private final ReportRepository repository;
    public ReportServiceImpl(ReportRepository repository) { this.repository = repository; }

    private String requiredText(String value, int limit) {
        if (value == null || value.isBlank() || value.strip().length() > limit)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid report text");
        return value.strip();
    }
    public Report submit(long studentId, String title, String description) {
        return repository.save(new Report(studentId, requiredText(title,120), requiredText(description,4000)));
    }
    public List<Report> list(Long studentId) {
        return studentId == null ? repository.findAllByOrderByIdDesc() : repository.findByStudentIdOrderByIdDesc(studentId);
    }
    public Report review(long id, Report.Status status) {
        if (status != Report.Status.IN_REVIEW && status != Report.Status.RESOLVED)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Choose a review status");
        Report report = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        report.setStatus(status);
        return repository.save(report);
    }
}

package com.klef.fsd.hack.Controller;

import com.klef.fsd.hack.Model.Report;
import com.klef.fsd.hack.Service.ReportService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class ReportController {
    record Submission(String title, String description) {}
    record Review(Report.Status status) {}
    private final ReportService service;
    public ReportController(ReportService service) { this.service = service; }

    @PostMapping("/reports")
    @ResponseStatus(HttpStatus.CREATED)
    public Report submit(HttpServletRequest request, @RequestBody Submission input) {
        PortalSession user = PortalSession.current(request);
        user.require(user.role().equals("Student"));
        return service.submit(user.studentId(), input.title(), input.description());
    }
    @GetMapping("/reports")
    public List<Report> list(HttpServletRequest request) {
        return service.list(PortalSession.current(request).studentId());
    }
    @PatchMapping("/reports/{id}/status")
    public Report review(HttpServletRequest request, @PathVariable long id, @RequestBody Review input) {
        PortalSession user = PortalSession.current(request);
        user.require(user.role().equals("Faculty") || user.role().equals("Admin"));
        return service.review(id, input.status());
    }
    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) session.invalidate();
    }
}

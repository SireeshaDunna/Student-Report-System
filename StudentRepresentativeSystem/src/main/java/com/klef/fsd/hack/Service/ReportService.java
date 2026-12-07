package com.klef.fsd.hack.Service;

import com.klef.fsd.hack.Model.Report;
import java.util.List;

public interface ReportService {
    Report submit(long studentId, String title, String description);
    List<Report> list(Long studentId);
    Report review(long id, Report.Status status);
}

package com.klef.fsd.hack.Model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "student_reports")
public class Report {
    public enum Status { SUBMITTED, IN_REVIEW, RESOLVED }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private long studentId;
    @Column(nullable = false, length = 120)
    private String title;
    @Column(nullable = false, length = 4000)
    private String description;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private Status status = Status.SUBMITTED;
    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected Report() {}
    public Report(long studentId, String title, String description) {
        this.studentId = studentId;
        this.title = title;
        this.description = description;
    }
    public Long getId() { return id; }
    public long getStudentId() { return studentId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Status getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public void setStatus(Status status) { this.status = status; }
}

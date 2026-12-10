package com.jfsd.quize.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "submissions")
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "test_id", nullable = false)
    private Long testId;

    @Column(name = "student_id", nullable = false)
    private String studentId;

    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SubmissionStatus status = SubmissionStatus.IN_PROGRESS;

    @Column(name = "total_score", nullable = false)
    private BigDecimal totalScore = BigDecimal.ZERO;

    public enum SubmissionStatus {
        IN_PROGRESS, SUBMITTED, EVALUATED
    }

    // Getters & Setters
    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "tab_switches")
    private Integer tabSwitches = 0;

    @Column(name = "last_question")
    private Integer lastQuestion = 0;

    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime v) { this.startedAt = v; }
    public int getTabSwitches() { return tabSwitches == null ? 0 : tabSwitches; }
    public void setTabSwitches(Integer v) { this.tabSwitches = v; }
    public int getLastQuestion() { return lastQuestion == null ? 0 : lastQuestion; }
    public void setLastQuestion(Integer v) { this.lastQuestion = v; }

    public Long getId() { return id; }

    public Long getTestId() { return testId; }
    public void setTestId(Long testId) { this.testId = testId; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }

    public SubmissionStatus getStatus() { return status; }
    public void setStatus(SubmissionStatus status) { this.status = status; }

    public BigDecimal getTotalScore() { return totalScore; }
    public void setTotalScore(BigDecimal totalScore) { this.totalScore = totalScore; }
}
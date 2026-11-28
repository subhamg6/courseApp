package com.subham.courseapp.dto;

import java.time.LocalDateTime;

public class ReviewResponse {

    private Long id;
    private String studentName;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;

    public ReviewResponse(Long id, String studentName,
                          Integer rating, String comment,
                          LocalDateTime createdAt) {
        this.id = id;
        this.studentName = studentName;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getStudentName() { return studentName; }
    public Integer getRating() { return rating; }
    public String getComment() { return comment; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
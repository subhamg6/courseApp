package com.subham.courseapp.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="enrollments",uniqueConstraints=@UniqueConstraint(columnNames={"user_id","course_id"}))
public class Enrollment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id",nullable=false) private User user;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="course_id",nullable=false) private Course course;
 private LocalDateTime enrolledAt; private String status;
 @PrePersist void init(){enrolledAt=LocalDateTime.now();if(status==null)status="ACTIVE";}
 public Long getId(){return id;} public User getUser(){return user;} public void setUser(User v){user=v;}
 public Course getCourse(){return course;} public void setCourse(Course v){course=v;} public LocalDateTime getEnrolledAt(){return enrolledAt;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}

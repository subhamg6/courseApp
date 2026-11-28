package com.subham.courseapp.entity;
import jakarta.persistence.*;
@Entity @Table(name="courses")
public class Course {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer id;
 @Column(nullable=false) private String courseName; private String trainerName; private Integer duration; private Double fees;
 public Integer getId(){return id;} public void setId(Integer v){id=v;} public String getCourseName(){return courseName;} public void setCourseName(String v){courseName=v;}
 public String getTrainerName(){return trainerName;} public void setTrainerName(String v){trainerName=v;}
 public Integer getDuration(){return duration;} public void setDuration(Integer v){duration=v;}
 public Double getFees(){return fees;} public void setFees(Double v){fees=v;}
}

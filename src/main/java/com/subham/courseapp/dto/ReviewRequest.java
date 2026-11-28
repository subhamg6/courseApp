package com.subham.courseapp.dto;
import jakarta.validation.constraints.*;
public class ReviewRequest {
 @NotNull @Min(1) @Max(5) private Integer rating;@Size(max=1000) private String comment;
 public Integer getRating(){return rating;}public void setRating(Integer v){rating=v;}public String getComment(){return comment;}public void setComment(String v){comment=v;}
}

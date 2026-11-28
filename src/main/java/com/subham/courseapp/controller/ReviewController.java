
package com.subham.courseapp.controller;

import com.subham.courseapp.dto.ReviewRequest;
import com.subham.courseapp.dto.ReviewResponse;
import com.subham.courseapp.service.ReviewService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

 private final ReviewService service;

 public ReviewController(ReviewService s) {
  service = s;
 }

 @PostMapping("/{courseId}")
 @ResponseStatus(HttpStatus.CREATED)
 public ReviewResponse add(
         @PathVariable Integer courseId,
         @Valid @RequestBody ReviewRequest r,
         Authentication a) {

  return service.add(
          a.getName(),
          courseId,
          r.getRating(),
          r.getComment()
  );
 }

 @GetMapping("/course/{courseId}")
 public List<ReviewResponse> course(
         @PathVariable Integer courseId) {

  return service.course(courseId);
 }

 @GetMapping("/my-reviews")
 public List<ReviewResponse> mine(Authentication a) {
  return service.mine(a.getName());
 }
}

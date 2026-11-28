
package com.subham.courseapp.service;

import com.subham.courseapp.dto.ReviewResponse;
import com.subham.courseapp.entity.*;
import com.subham.courseapp.repo.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

 private final ReviewRepository repo;
 private final UserRepository users;
 private final ICourseRepo courses;

 public ReviewService(ReviewRepository r, UserRepository u, ICourseRepo c) {
  repo = r;
  users = u;
  courses = c;
 }

 public ReviewResponse add(String email, Integer id,
                           Integer rating, String comment) {

  User u = users.findByEmail(email).orElseThrow();
  Course c = courses.findById(id).orElseThrow();

  if (rating == null || rating < 1 || rating > 5) {
   throw new IllegalArgumentException("Rating must be 1 to 5");
  }

  if (repo.existsByUserAndCourse(u, c)) {
   throw new IllegalArgumentException("Already reviewed");
  }

  Review r = new Review();
  r.setUser(u);
  r.setCourse(c);
  r.setRating(rating);
  r.setComment(comment);

  Review saved = repo.save(r);

  return convertToResponse(saved);
 }

 public List<ReviewResponse> course(Integer id) {

  Course c = courses.findById(id).orElseThrow();

  return repo.findByCourse(c)
          .stream()
          .map(this::convertToResponse)
          .toList();
 }

 public List<ReviewResponse> mine(String email) {

  User u = users.findByEmail(email).orElseThrow();

  return repo.findByUser(u)
          .stream()
          .map(this::convertToResponse)
          .toList();
 }

 private ReviewResponse convertToResponse(Review review) {

  return new ReviewResponse(
          review.getId(),
          review.getUser().getFullName(),
          review.getRating(),
          review.getComment(),
          review.getCreatedAt()
  );
 }
}

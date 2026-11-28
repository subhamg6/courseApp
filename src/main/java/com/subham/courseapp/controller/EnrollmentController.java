package com.subham.courseapp.controller;
import com.subham.courseapp.entity.Enrollment;import com.subham.courseapp.service.EnrollmentService;import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import org.springframework.security.core.Authentication;import java.util.List;
@RestController @RequestMapping("/api/enrollments")
public class EnrollmentController {
 private final EnrollmentService service;public EnrollmentController(EnrollmentService s){service=s;}
 @PostMapping("/{courseId}") @ResponseStatus(HttpStatus.CREATED) public Enrollment enroll(@PathVariable Integer courseId,Authentication a){return service.enroll(a.getName(),courseId);}
 @GetMapping("/my-courses") public List<Enrollment> mine(Authentication a){return service.mine(a.getName());}
}

package com.subham.courseapp.controller;
import com.subham.courseapp.entity.Course;import com.subham.courseapp.repo.ICourseRepo;import jakarta.validation.Valid;import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/courses")
public class CourseRestController {
 private final ICourseRepo repo;public CourseRestController(ICourseRepo r){repo=r;}
 @GetMapping public List<Course> all(){return repo.findAll();}
 @GetMapping("/{id}") public Course one(@PathVariable Integer id){return repo.findById(id).orElseThrow();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Course create(@RequestBody Course c){c.setId(null);return repo.save(c);}
 @PutMapping("/{id}") public Course update(@PathVariable Integer id,@RequestBody Course c){Course x=repo.findById(id).orElseThrow();x.setCourseName(c.getCourseName());x.setTrainerName(c.getTrainerName());x.setDuration(c.getDuration());x.setFees(c.getFees());return repo.save(x);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Integer id){repo.deleteById(id);}
}

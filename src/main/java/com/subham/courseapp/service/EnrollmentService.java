package com.subham.courseapp.service;
import com.subham.courseapp.entity.*;import com.subham.courseapp.repo.*;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import java.util.List;
@Service public class EnrollmentService {
 private final EnrollmentRepository repo;private final UserRepository users;private final ICourseRepo courses;private final EmailService email;
 public EnrollmentService(EnrollmentRepository r,UserRepository u,ICourseRepo c,EmailService e){repo=r;users=u;courses=c;email=e;}
 @Transactional public Enrollment enroll(String emailAddress,Integer id){User u=users.findByEmail(emailAddress).orElseThrow();Course c=courses.findById(id).orElseThrow();
  if(repo.existsByUserAndCourse(u,c))throw new IllegalArgumentException("Already enrolled in this course");
  Enrollment en=new Enrollment();en.setUser(u);en.setCourse(c);Enrollment saved=repo.save(en);email.enrolled(u.getEmail(),c.getCourseName());return saved;}
 public List<Enrollment> mine(String emailAddress){return repo.findByUser(users.findByEmail(emailAddress).orElseThrow());}
 public List<Enrollment> trainerStudents(String trainer){return repo.findByCourse_TrainerName(trainer);}
}

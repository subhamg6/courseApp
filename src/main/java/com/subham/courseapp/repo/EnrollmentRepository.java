package com.subham.courseapp.repo;
import com.subham.courseapp.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface EnrollmentRepository extends JpaRepository<Enrollment,Long>{
 boolean existsByUserAndCourse(User user,Course course); List<Enrollment> findByUser(User user); List<Enrollment> findByCourse_TrainerName(String trainerName);
}

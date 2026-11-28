package com.subham.courseapp.repo;
import com.subham.courseapp.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface ReviewRepository extends JpaRepository<Review,Long>{
 boolean existsByUserAndCourse(User user,Course course); List<Review> findByCourse(Course course); List<Review> findByUser(User user);
}

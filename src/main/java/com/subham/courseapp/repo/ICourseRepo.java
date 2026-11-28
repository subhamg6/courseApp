package com.subham.courseapp.repo;
import com.subham.courseapp.entity.Course; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface ICourseRepo extends JpaRepository<Course,Integer>{List<Course> findByTrainerName(String trainerName);}

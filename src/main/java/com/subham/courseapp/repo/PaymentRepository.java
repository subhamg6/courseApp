package com.subham.courseapp.repo;
import com.subham.courseapp.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface PaymentRepository extends JpaRepository<Payment,Long>{boolean existsByEnrollment(Enrollment enrollment);List<Payment> findByEnrollment_User(User user);}

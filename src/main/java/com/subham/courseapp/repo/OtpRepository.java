package com.subham.courseapp.repo;
import com.subham.courseapp.entity.OTP; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface OtpRepository extends JpaRepository<OTP,Long>{Optional<OTP> findTopByEmailOrderByIdDesc(String email);void deleteByEmail(String email);}

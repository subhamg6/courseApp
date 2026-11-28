package com.subham.courseapp.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="otps")
public class OTP {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String email; private String otp; private LocalDateTime expiryTime; private boolean verified;
 public Long getId(){return id;} public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getOtp(){return otp;} public void setOtp(String v){otp=v;} public LocalDateTime getExpiryTime(){return expiryTime;} public void setExpiryTime(LocalDateTime v){expiryTime=v;}
 public boolean isVerified(){return verified;} public void setVerified(boolean v){verified=v;}
}

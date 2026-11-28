package com.subham.courseapp.dto;
import jakarta.validation.constraints.*;
public class VerifyOtpRequest {
 @Email @NotBlank private String email;@Pattern(regexp="\\d{6}") private String otp;
 public String getEmail(){return email;}public void setEmail(String v){email=v;}public String getOtp(){return otp;}public void setOtp(String v){otp=v;}
}

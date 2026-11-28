package com.subham.courseapp.dto;
import jakarta.validation.constraints.*;
public class RegisterRequest {
 @NotBlank private String fullName;@Email @NotBlank private String email;@Size(min=8) private String password;@NotBlank private String confirmPassword;
 public String getFullName(){return fullName;}public void setFullName(String v){fullName=v;}public String getEmail(){return email;}public void setEmail(String v){email=v;}
 public String getPassword(){return password;}public void setPassword(String v){password=v;}public String getConfirmPassword(){return confirmPassword;}public void setConfirmPassword(String v){confirmPassword=v;}
}

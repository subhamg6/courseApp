package com.subham.courseapp.service;
import com.subham.courseapp.dto.*; import com.subham.courseapp.entity.*; import com.subham.courseapp.repo.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.security.SecureRandom; import java.time.LocalDateTime; import java.util.Map;
@Service public class AuthService {
 private final UserRepository users;private final OtpRepository otps;private final PasswordEncoder encoder;private final EmailService email;private final JwtService jwt;private final SecureRandom random=new SecureRandom();
 public AuthService(UserRepository u,OtpRepository o,PasswordEncoder p,EmailService e,JwtService j){users=u;otps=o;encoder=p;email=e;jwt=j;}
 @Transactional public String register(RegisterRequest r){
  if(!r.getPassword().equals(r.getConfirmPassword()))throw new IllegalArgumentException("Passwords do not match");
  if(users.existsByEmail(r.getEmail()))throw new IllegalArgumentException("Email already registered");
  User u=new User();u.setFullName(r.getFullName());u.setEmail(r.getEmail());u.setPassword(encoder.encode(r.getPassword()));u.setRole(Role.STUDENT);u.setEnabled(false);users.save(u);
  String code=String.format("%06d",random.nextInt(1_000_000));OTP o=new OTP();o.setEmail(r.getEmail());o.setOtp(encoder.encode(code));o.setExpiryTime(LocalDateTime.now().plusMinutes(5));otps.deleteByEmail(r.getEmail());otps.save(o);email.otp(r.getEmail(),code);return "Registration submitted. Verify the OTP sent to your email.";
 }
 @Transactional public String verify(String emailAddress,String code){
  User u=users.findByEmail(emailAddress).orElseThrow(()->new IllegalArgumentException("User not found"));
  OTP o=otps.findTopByEmailOrderByIdDesc(emailAddress).orElseThrow(()->new IllegalArgumentException("OTP not found"));
  if(o.isVerified()||o.getExpiryTime().isBefore(LocalDateTime.now())||!encoder.matches(code,o.getOtp()))throw new IllegalArgumentException("Invalid or expired OTP");
  o.setVerified(true);u.setEnabled(true);return "Email verified successfully";
 }
 public Map<String,String> login(LoginRequest r){
  User u=users.findByEmail(r.getEmail()).orElseThrow(()->new IllegalArgumentException("Invalid credentials"));
  if(!u.isEnabled()||!encoder.matches(r.getPassword(),u.getPassword()))throw new IllegalArgumentException("Invalid credentials or email not verified");
  return Map.of("token",jwt.create(u),"role",u.getRole().name(),"name",u.getFullName());
 }
}

package com.subham.courseapp.controller;
import com.subham.courseapp.dto.*;import com.subham.courseapp.service.AuthService;import jakarta.validation.Valid;import org.springframework.http.ResponseEntity;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthService auth;public AuthController(AuthService a){auth=a;}
 @PostMapping("/register") public ResponseEntity<Map<String,String>> register(@Valid @RequestBody RegisterRequest r){return ResponseEntity.ok(Map.of("message",auth.register(r)));}
 @PostMapping("/verify-otp") public ResponseEntity<Map<String,String>> verify(@Valid @RequestBody VerifyOtpRequest r){return ResponseEntity.ok(Map.of("message",auth.verify(r.getEmail(),r.getOtp())));}
 @PostMapping("/login") public ResponseEntity<Map<String,String>> login(@Valid @RequestBody LoginRequest r){return ResponseEntity.ok(auth.login(r));}
}

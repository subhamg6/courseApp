package com.subham.courseapp.controller;
import com.subham.courseapp.entity.Payment;import com.subham.courseapp.service.PaymentService;import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import org.springframework.security.core.Authentication;import java.util.List;
@RestController @RequestMapping("/api/payments")
public class PaymentController {
 private final PaymentService service;public PaymentController(PaymentService s){service=s;}
 @PostMapping("/{enrollmentId}") @ResponseStatus(HttpStatus.CREATED) public Payment pay(@PathVariable Long enrollmentId,Authentication a){return service.pay(a.getName(),enrollmentId);}
 @GetMapping("/my-payments") public List<Payment> mine(Authentication a){return service.mine(a.getName());}
}

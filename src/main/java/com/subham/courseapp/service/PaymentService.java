package com.subham.courseapp.service;
import com.subham.courseapp.entity.*;import com.subham.courseapp.repo.*;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import java.math.BigDecimal;import java.util.*;
@Service public class PaymentService {
 private final PaymentRepository repo;private final EnrollmentRepository enrollments;private final UserRepository users;private final EmailService email;
 public PaymentService(PaymentRepository p,EnrollmentRepository e,UserRepository u,EmailService m){repo=p;enrollments=e;users=u;email=m;}
 @Transactional public Payment pay(String emailAddress,Long id){User u=users.findByEmail(emailAddress).orElseThrow();Enrollment en=enrollments.findById(id).orElseThrow();
  if(!en.getUser().getId().equals(u.getId()))throw new IllegalArgumentException("Cannot pay for another user's enrollment");if(repo.existsByEnrollment(en))throw new IllegalArgumentException("Payment already exists");
  Payment p=new Payment();p.setEnrollment(en);p.setAmount(BigDecimal.valueOf(en.getCourse().getFees()));p.setStatus("SUCCESS");p.setTransactionReference("DUMMY-"+UUID.randomUUID());Payment saved=repo.save(p);email.paid(u.getEmail(),en.getCourse().getCourseName(),saved.getAmount().toString());return saved;}
 public List<Payment> mine(String emailAddress){return repo.findByEnrollment_User(users.findByEmail(emailAddress).orElseThrow());}
}

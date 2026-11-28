package com.subham.courseapp.service;
import org.springframework.beans.factory.annotation.Value; import org.springframework.mail.SimpleMailMessage; import org.springframework.mail.javamail.JavaMailSender; import org.springframework.stereotype.Service;
@Service public class EmailService {
 private final JavaMailSender mail; @Value("${spring.mail.username:}") private String from;
 public EmailService(JavaMailSender mail){this.mail=mail;}
 private void send(String to,String subject,String body){if(from==null||from.isBlank())return;SimpleMailMessage m=new SimpleMailMessage();m.setFrom(from);m.setTo(to);m.setSubject(subject);m.setText(body);mail.send(m);}
 public void otp(String to,String code){send(to,"LMS verification OTP","Your OTP is "+code+". It expires in 5 minutes.");}
 public void enrolled(String to,String course){send(to,"Enrollment successful","You enrolled in "+course+".");}
 public void paid(String to,String course,String amount){send(to,"Payment confirmation","Dummy payment successful for "+course+". Amount: "+amount);}
}

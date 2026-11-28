
package com.subham.courseapp.service;

import com.resend.Resend;
import com.resend.core.exception.ResendException;
import com.resend.services.emails.model.CreateEmailOptions;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Value("${RESEND_API_KEY:}")
    private String apiKey;

    @Value("${RESEND_FROM:onboarding@resend.dev}")
    private String from;

    private void send(String to, String subject, String body) {

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("RESEND_API_KEY is missing");
        }

        try {
            Resend resend = new Resend(apiKey);

            CreateEmailOptions params = CreateEmailOptions.builder()
                    .from(from)
                    .to(to)
                    .subject(subject)
                    .text(body)
                    .build();

            resend.emails().send(params);

            System.out.println("Email sent successfully to: " + to);

        } catch (ResendException e) {
            throw new RuntimeException("Failed to send email using Resend", e);
        }
    }

    public void otp(String to, String code) {
        send(to, "LMS verification OTP",
                "Your OTP is " + code + ". It expires in 5 minutes.");
    }

    public void enrolled(String to, String course) {
        send(to, "Enrollment successful",
                "You enrolled in " + course + ".");
    }

    public void paid(String to, String course, String amount) {
        send(to, "Payment confirmation",
                "Dummy payment successful for " + course
                        + ". Amount: " + amount);
    }
}

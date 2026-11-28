package com.subham.courseapp.entity;
import jakarta.persistence.*; import java.math.BigDecimal; import java.time.LocalDateTime;
@Entity @Table(name="payments")
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(fetch=FetchType.LAZY) @JoinColumn(name="enrollment_id",nullable=false,unique=true) private Enrollment enrollment;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal amount; private String status; private String transactionReference; private LocalDateTime paymentDate;
 @PrePersist void init(){paymentDate=LocalDateTime.now();}
 public Long getId(){return id;} public Enrollment getEnrollment(){return enrollment;} public void setEnrollment(Enrollment v){enrollment=v;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;} public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public String getTransactionReference(){return transactionReference;} public void setTransactionReference(String v){transactionReference=v;} public LocalDateTime getPaymentDate(){return paymentDate;}
}

package com.telecom.complaintservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.telecom.complaintservice")
public class ComplaintServiceApplication {
  public static void main(String[] args) {
    SpringApplication.run(ComplaintServiceApplication.class, args);
  }
}

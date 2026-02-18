package com.telecom.planservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.telecom.planservice")
public class PlanServiceApplication {
  public static void main(String[] args) {
    SpringApplication.run(PlanServiceApplication.class, args);
  }
}

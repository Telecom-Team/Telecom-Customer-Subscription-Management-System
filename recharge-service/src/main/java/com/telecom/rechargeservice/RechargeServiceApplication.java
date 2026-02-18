package com.telecom.rechargeservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients(basePackages = "com.telecom.rechargeservice.client")
@SpringBootApplication(scanBasePackages = "com.telecom.rechargeservice")
public class RechargeServiceApplication {
  public static void main(String[] args) {
    SpringApplication.run(RechargeServiceApplication.class, args);
  }
}

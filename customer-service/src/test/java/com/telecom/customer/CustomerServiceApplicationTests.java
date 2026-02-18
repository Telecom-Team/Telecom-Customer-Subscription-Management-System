package com.telecom.customer;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.telecom.customerservice.CustomerServiceApplication;

@SpringBootTest(
    classes = CustomerServiceApplication.class,
    properties = {
        "spring.cloud.config.enabled=false",
        "eureka.client.enabled=false",
        "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration,org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration"
    }
)
class CustomerServiceApplicationTests {

  @Test
  void contextLoads() {
  }
}

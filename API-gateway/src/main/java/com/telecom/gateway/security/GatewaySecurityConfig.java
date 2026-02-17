package com.telecom.gateway.security;


import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;

@Configuration
@EnableWebFluxSecurity
public class GatewaySecurityConfig {

  @Value("${jwt.secret:jwtsecret}")
  private String jwtSecret;

    @Bean
    SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
    return http
      .csrf(ServerHttpSecurity.CsrfSpec::disable)
      .authorizeExchange(ex -> ex
        .pathMatchers("/auth/**", "/actuator/**").permitAll()
        .anyExchange().authenticated()
      )
      .oauth2ResourceServer(oauth -> oauth.jwt(jwt -> {}))
      .build();
  }

    @Bean
    ReactiveJwtDecoder jwtDecoder() {
    var key = new SecretKeySpec(jwtSecret.getBytes(), "HmacSHA256");
    return NimbusReactiveJwtDecoder.withSecretKey(key).build();
  }
}

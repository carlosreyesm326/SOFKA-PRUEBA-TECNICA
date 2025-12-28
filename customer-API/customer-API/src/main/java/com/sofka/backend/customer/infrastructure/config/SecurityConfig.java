package com.sofka.backend.customer.infrastructure.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.security.SecureRandom;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoderConfigurable(
            @Value("${security.password.salt:DefaultSalt123!@#}") String salt,
            @Value("${security.password.strength:12}") int strength) {

        SecureRandom secureRandom = new SecureRandom();
        secureRandom.setSeed(salt.getBytes());

        return new BCryptPasswordEncoder(strength, secureRandom);
    }

}

package org.example.config;

import org.example.service.EmailService;
import org.example.service.MessageService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class AppConfig {
    @Bean("customEmail")
    @Primary
    public MessageService customEmail() { return new EmailService(); }
}

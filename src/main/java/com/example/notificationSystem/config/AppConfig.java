package com.example.notificationSystem.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public String emailConfig() {
        return "Email Configuration: SMTP Server configured";
    }

    @Bean
    public String smsConfig() {
        return "SMS Configuration: Twilio API configured";
    }

    @Bean
    public String pushConfig() {
        return "Push Configuration: Firebase configured";
    }
}
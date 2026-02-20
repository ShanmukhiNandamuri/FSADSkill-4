package com.skill4;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {
        return new Student(102, "Abhiram", "AI & Data Science", 3);
    }
}

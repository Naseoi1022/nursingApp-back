package com.example.springbootapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication  // com.example.springbootapp 하위의 컴포넌트 자동 스캔
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

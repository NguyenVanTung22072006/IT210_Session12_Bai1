package com.example.it210_session12_bai1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class HospitalApplication {
    public static void main(String[] args) {
        SpringApplication.run(HospitalApplication.class, args);
    }
    @PostConstruct
    public void init() {
        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }
}
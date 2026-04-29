package com.example.studentapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.studentapp")
public class StudentappApplication {
	public static void main(String[] args) {
		SpringApplication.run(StudentappApplication.class, args);
	}
}
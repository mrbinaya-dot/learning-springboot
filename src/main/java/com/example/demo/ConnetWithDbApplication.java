package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class ConnetWithDbApplication {
	@Autowired
	StudentRepository sturep;
	public static void main(String[] args) {
		SpringApplication.run(ConnetWithDbApplication.class, args);
	}
		@GetMapping("/getdata")
		public Iterable<Student> getData(){
		return sturep.findAll();
		}
}

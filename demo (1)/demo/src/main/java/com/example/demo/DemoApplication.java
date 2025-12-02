package com.example.demo;

import com.example.demo.customAnnotation.MyNewCustomAnnotation;
import com.example.demo.service.EmployeeService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

		MyNewCustomAnnotation annotation= EmployeeService.class.getAnnotation(MyNewCustomAnnotation.class);
		 System.out.println("Annotation Value: " + annotation.value());
		SpringApplication.run(DemoApplication.class, args);
	}
}

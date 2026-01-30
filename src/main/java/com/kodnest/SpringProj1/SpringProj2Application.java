package com.kodnest.SpringProj1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication
public class SpringProj2Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringProj1Application.class, args);

        Address addr = new Address("HouseNo23", "Karnataka");
        Student st = new Student(12, "Omkar", addr);

        System.out.println(st);
    }
}



package com.kodnest.SpringProj1;

import org.springframework.boot.SpringApplication;
//import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
//import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringProj1Application {

	public static void main(String[] args) {
	    ApplicationContext ac	= SpringApplication.run(SpringProj1Application.class, args);
	    SpringApplication.run(SpringProj1Application.class, args);
		Student1 st = ac.getBean(Student1.class);
		System.out.println(st.getRoll());
		System.out.println(st.getName());
	}
	
}

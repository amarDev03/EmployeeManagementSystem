package com.amar.ems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeManagementSystemApplication {

	public static void main(String[] args) {
		
		SpringApplication.run(EmployeeManagementSystemApplication.class, args);
	}
}


/*
package com.amar.ems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeManagementSystemApplication {

	public static void main(String[] args) {
	
		SpringApplication.run(EmployeeManagementSystemApplication.class, args);
	
		System.out.println("=========================================");
		System.out.println("MAIL_USERNAME: " + System.getenv("MAIL_USERNAME"));
		System.out.println("MAIL_PASSWORD Status: " + (System.getenv("MAIL_PASSWORD") != null ? "FOUND" : "NULL"));
		System.out.println("=========================================");
	}
}

*/

package com.example.securitypractice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SecuritypracticeApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecuritypracticeApplication.class, args);
	}

}

/*

NEXT STEPS
- Delete workflows/removing dev from workflow
- Integrate registration and login authourization
- custom get methods for managers and devs to view only what they are assigned to
- methods to update workflow/node information (changing the progress level, changing pm, etc)

 */
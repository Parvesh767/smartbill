package com.smartbill;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
@EntityScan("com.smartbill.entity")
public class SmartbillApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartbillApplication.class, args);
		
		  BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	        String rawPassword = "admin123"; // your desired password
	        String encodedPassword = encoder.encode(rawPassword);
	        System.out.println(encodedPassword);
	}


}

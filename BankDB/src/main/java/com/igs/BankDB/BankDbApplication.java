package com.igs.BankDB;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
Controller → Service → Repository → Entity (DB)
                ↓
              DTO (API)
 */

@SpringBootApplication
public class BankDbApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankDbApplication.class, args);
	}
}

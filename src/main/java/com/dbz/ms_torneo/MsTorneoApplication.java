package com.dbz.ms_torneo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsTorneoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsTorneoApplication.class, args);
	}

}

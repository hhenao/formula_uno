package com.F1hub.principal;

import com.F1hub.principal.service.IUploadFileService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PrincipalApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrincipalApplication.class, args);
	}
        
        @Bean
	CommandLineRunner init(IUploadFileService uploadFileService) {
		return args -> {
			uploadFileService.init();
		};
	}

}

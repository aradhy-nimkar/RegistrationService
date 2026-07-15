package com.eauction.RegistrationService;

import com.eauction.RegistrationService.configuration.record.DbConfigurationModel;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import java.util.List;
import java.util.stream.Stream;

@SpringBootApplication
@EnableConfigurationProperties(value = {DbConfigurationModel.class})
public class RegistrationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(RegistrationServiceApplication.class, args);
	}

}

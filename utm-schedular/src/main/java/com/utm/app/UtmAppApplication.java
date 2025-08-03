package com.utm.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.utm.app.property.FileStorageProperties;

@SpringBootApplication
@ComponentScan(basePackages = { "com.utm.app" })
@EnableConfigurationProperties({ FileStorageProperties.class })
@EnableScheduling
public class UtmAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(UtmAppApplication.class, args);
	}

}

package com.demo.my_backend_java;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
@EnableCaching
public class MyBackendJavaApplication {

	public static void main(String[] args) {

		Dotenv.configure()
			.directory("./")
			.ignoreIfMissing()
			.systemProperties()
			.load();
			
		SpringApplication.run(MyBackendJavaApplication.class, args);
	}

}

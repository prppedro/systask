package org.tadeu.systask;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class SystaskApplication {

	@RequestMapping("/")
	String teste()
	{
		return "aaaaaaaaaaa"; 
	}

	public static void main(String[] args) {
		SpringApplication.run(SystaskApplication.class, args);
	}

}

package com.jrperin.vendas_online;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@SpringBootApplication
@EnableWebMvc
public class VendasOnlineApplication {

	public static void main(String[] args) {
		SpringApplication.run(VendasOnlineApplication.class, args);
	}

}

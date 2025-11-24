package com.mglessa.security_teste.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Profile({ "dev" })
@Configuration
public class DevConfig implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Rodando em dev");

	}

}

package com.byron.w3wallet;

import org.springframework.boot.SpringApplication;

public class TestW3walletApplication {

	public static void main(String[] args) {
		SpringApplication.from(W3walletApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

package com.byron.w3wallet;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class W3walletApplicationTests {

	@Test
	void contextLoads() {
	}

}

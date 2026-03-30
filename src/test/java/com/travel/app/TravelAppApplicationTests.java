package com.travel.app;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.cloud.azure.keyvault.secret.property-source-enabled=false",
		"app.username=test-user",
		"app.password=test-pass"
})
class TravelAppApplicationTests {

	@Test
	void contextLoads() {
	}
}

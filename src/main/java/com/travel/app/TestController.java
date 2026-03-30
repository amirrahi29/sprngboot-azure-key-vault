package com.travel.app;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

	@Value("${app.username}")
	private String username;

	@Value("${app.password}")
	private String password;

	@GetMapping("/test")
	public Map<String, String> test() {
		return Map.of("username", username, "password", password);
	}
}

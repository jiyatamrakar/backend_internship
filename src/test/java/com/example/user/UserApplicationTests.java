package com.example.user;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootTest
@RestController
class UserApplicationTests {

	@Test
	void contextLoads() {
	}
 @GetMapping("/api/test")
    public String test() {
        return "API is working!";
    }
}

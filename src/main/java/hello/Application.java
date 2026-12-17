package hello;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@GetMapping(value = "/", produces = "text/html")
	String index(@RequestParam(defaultValue = "0") int clicks) {
		return """
			<!doctype html>
			<body style="margin: 0; height: 100vh; display: grid; place-items: center">
			<a href="?clicks=%d" style="font-size: 32px; color: inherit; text-decoration: none">You clicked %d times</a>
			""".formatted(clicks + 1, clicks);
	}
}

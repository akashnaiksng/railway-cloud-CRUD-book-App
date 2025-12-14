package in.akashnaik;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;


@OpenAPIDefinition(
		info = @Info(
				title = "Book API",
				version = "1.0",
				description = "API documentation for add/update/fetch/delete Book"
		)
)
@SpringBootApplication
public class SwagerApplication {
	public static void main(String[] args) {
		SpringApplication.run(SwagerApplication.class, args);
	}
}

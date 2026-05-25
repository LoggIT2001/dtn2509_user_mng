package loggit.vti.dtn2509;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity
public class Dtn2509Application {

	public static void main(String[] args) {
		SpringApplication.run(Dtn2509Application.class, args);
	}

}

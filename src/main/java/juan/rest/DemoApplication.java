package juan.rest;

import juan.rest.model.User;
import juan.rest.repository.UserJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner initData(
			UserJpaRepository UserRepository,
			PasswordEncoder passwordEncoder) {
		return args -> {
			if (UserRepository.count() == 0) {
				User admin = User.builder()
						.email("admin@gmail.com")
						.password(passwordEncoder.encode("admin123"))
						.build();
				UserRepository.save(admin);
			}
		};
	}
}

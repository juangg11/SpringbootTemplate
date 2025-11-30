package juan.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@org.springframework.context.annotation.Bean
	public org.springframework.boot.CommandLineRunner initData(
			juan.rest.repository.EmployeeJpaRepository employeeRepository,
			org.springframework.security.crypto.password.PasswordEncoder passwordEncoder) {
		return args -> {
			if (employeeRepository.count() == 0) {
				juan.rest.model.Employee admin = juan.rest.model.Employee.builder()
						.dni("12345678A")
						.name("Admin User")
						.username("admin")
						.password(passwordEncoder.encode("admin123"))
						.isAdmin(true)
						.build();
				employeeRepository.save(admin);
				System.out.println("Usuario ADMIN creado: username='admin', password='admin123'");
			}
		};
	}
}

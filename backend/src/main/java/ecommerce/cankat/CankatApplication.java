package ecommerce.cankat;

import ecommerce.cankat.dto.JwtAuthenticationResponseDTO;
import ecommerce.cankat.dto.UserLoginRequestDTO;
import ecommerce.cankat.enums.Role;
import ecommerce.cankat.model.User;
import ecommerce.cankat.repository.UserRepository;
import ecommerce.cankat.service.impl.AuthenticationServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class CankatApplication implements CommandLineRunner {

	private static final Logger logger = LoggerFactory.getLogger(CankatApplication.class);
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	private final AuthenticationServiceImpl authenticationServiceImpl;

	public CankatApplication(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationServiceImpl authenticationServiceImpl) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.authenticationServiceImpl = authenticationServiceImpl;
	}

	public static void main(String[] args) {
		SpringApplication.run(CankatApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception{
		boolean adminExists = userRepository.existsByRole(Role.ADMIN);
		if(!adminExists){
			User user = new User();
			user.setFirstName("admin");
			user.setLastName("admin123");
			user.setEmail("admin@admin.com");
			user.setPassword(passwordEncoder.encode("admin1"));
			user.setRole(Role.ADMIN);
			user.setActive(true);

			userRepository.save(user);
			JwtAuthenticationResponseDTO response = authenticationServiceImpl.login(
					new UserLoginRequestDTO("admin@admin.com", "admin1")
			);

			logger.info("Admin created: {}", user);
			logger.info("Access Token: {}", response.getAccessToken());
			logger.info("Refresh Token: {}", response.getRefreshToken());
			logger.info("Refresh Token Expiry: {}", response.getRefreshTokenExpiry());
		}
	}
}



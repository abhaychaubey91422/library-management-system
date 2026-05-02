package com.library;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.library.model.Role;
import com.library.model.User;
import com.library.repository.UserRepository;

@SpringBootApplication
public class LibraryManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementApplication.class, args);
	}
	 
	 @Bean
	    CommandLineRunner init(UserRepository userRepo, PasswordEncoder encoder) {
	        return args -> {
	            if (userRepo.findByUsername("namishmittal").isEmpty()) {
	                User admin = new User();
	                admin.setUsername("namishmittal");
	                admin.setPassword(encoder.encode("namishmittal123"));
	                admin.setEmail("namishmittal21@gmail.com");
	                admin.setFullName("namishmittalr");
	                admin.setRole(Role.ROLE_ADMIN);
	                userRepo.save(admin);
	                System.out.println("✅ Admin created");
	            }
	            if (userRepo.findByUsername("john").isEmpty()) {
	                User user = new User();
	                user.setUsername("john");
	                user.setPassword(encoder.encode("john123"));
	                user.setEmail("namishmittal21@gmail.com");  // ← Yahan real email daalo
	                user.setFullName("John Doe");
	                user.setRole(Role.ROLE_USER);
	                userRepo.save(user);
	                System.out.println("✅ User john created");
	            }
	        };
	    }
}

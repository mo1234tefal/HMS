package com.mo.hms;

import com.mo.hms.entity.User;
import com.mo.hms.enums.Role;
import com.mo.hms.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@RequiredArgsConstructor
public class HmsApplication {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(HmsApplication.class, args);
    }

    @Bean
    public CommandLineRunner initDatabase() {
        return args -> {
            User adminAccount = userRepo.findByRole(Role.ADMIN);

            if (adminAccount == null) {
                User user = new User();
                user.setUsername("Mohamed");
                user.setEmail("m@gmail.com");
                user.setRole(Role.ADMIN);
                user.setPassword(passwordEncoder.encode("mohamed"));
                userRepo.save(user);
                System.out.println(">>> Initial SUPER_ADMIN account created successfully.");
            }
        };

    }
}

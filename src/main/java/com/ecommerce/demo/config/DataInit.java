package com.ecommerce.demo.config;

import com.ecommerce.demo.entity.User;
import com.ecommerce.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataInit {
    @Bean
    CommandLineRunner createAdmin(UserRepository repo, PasswordEncoder encoder){
        return args -> {
            if (repo.findByEmail("ekloukossijean@gmail.com").isEmpty()) {
                User a = new User();
                a.setEmail("ekloukossijean@gmail.com");
                a.setPassword(encoder.encode("Jean-/2002"));
                a.setFirstName("Kossi Jean");
                a.setLastName("EKLOU");
                a.setRoles(List.of("ADMIN","USER"));
                repo.save(a);
            }
        };
    }
}
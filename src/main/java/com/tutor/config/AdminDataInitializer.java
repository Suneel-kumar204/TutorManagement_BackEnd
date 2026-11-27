
package com.tutor.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.tutor.model.User;
import com.tutor.repository.UserRepository;

@Component
public class AdminDataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository repo;

    private BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    @Override
    public void run(String... args) throws Exception {

    	if (repo.findByUsername("admin").isEmpty())  {

            User admin = new User();

            admin.setName("Administrator");
            admin.setUsername("admin");
            admin.setPhonenumber("9000000000");
            admin.setPassword(encoder.encode("Admin@123"));
            admin.setRole("ADMIN");

            repo.save(admin);

            System.out.println("Admin Account Created Successfully");
        }
    }
}

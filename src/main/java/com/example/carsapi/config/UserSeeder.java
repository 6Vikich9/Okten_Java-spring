package com.example.carsapi.config;

import com.example.carsapi.dao.UserDAO;
import com.example.carsapi.models.Role;
import com.example.carsapi.models.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserSeeder implements CommandLineRunner
{

    private final UserDAO userDAO;
    private final PasswordEncoder passwordEncoder;
    private final String adminPassword;
    private final String managerPassword;

    public UserSeeder(UserDAO userDAO, PasswordEncoder passwordEncoder,
                      @Value("${security.admin-password}") String adminPassword,
                      @Value("${security.manager-password}") String managerPassword) {
        this.userDAO = userDAO;
        this.passwordEncoder = passwordEncoder;
        this.adminPassword = adminPassword;
        this.managerPassword = managerPassword;
    }

    @Override
    public void run(String... args) {
        create("admin", adminPassword, Role.ADMIN);
        create("manager", managerPassword, Role.MANAGER);
    }

    private void create(String username, String password, Role role) {
        if (!userDAO.existsByUsername(username)) {
            userDAO.save(new User(username, passwordEncoder.encode(password), role));
        }
    }
}


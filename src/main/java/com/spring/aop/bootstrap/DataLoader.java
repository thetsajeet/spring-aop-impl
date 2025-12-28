package com.spring.aop.bootstrap;

import com.spring.aop.model.User;
import com.spring.aop.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserService userService;

    @Override
    public void run(String... args) throws Exception {
        userService.createUser(new User(null, "Alice Smith", "alice@example.com"));
        userService.createUser(new User(null, "Bob Jones", "bob@example.com"));
        
        System.out.println("Loaded 2 users into in-memory database.");
    }
}

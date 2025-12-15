package com.example;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class UserService {
    @Inject
    UserRepository userRepository;

    public List<User> getActiveUsers() {
        return userRepository.listAll();
    }

    public List<User1> getDummyUsers() {
        return List.of(new User1(1, "Alice", "alice@quarkus.com"));
    }

    public void insertUser(User user) {
        userRepository.persist(user);
    }
}

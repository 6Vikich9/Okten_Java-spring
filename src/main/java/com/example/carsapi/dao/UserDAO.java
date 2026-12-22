package com.example.carsapi.dao;

import com.example.carsapi.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface UserDAO extends MongoRepository<User, String>
{

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
}


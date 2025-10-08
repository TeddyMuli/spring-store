package com.example.store.repositories;

import com.example.store.models.User;
import org.springframework.data.repository.CrudRepository;

public class UserRepository extends CrudRepository<User, Long> {
}

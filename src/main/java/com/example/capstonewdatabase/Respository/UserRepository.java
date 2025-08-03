package com.example.capstonewdatabase.Respository;

import com.example.capstonewdatabase.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {
}

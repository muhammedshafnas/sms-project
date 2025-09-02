package com.example.sms;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Integer>{
    User findByUsername(String username);
    User findByEmail(String email);
    List<User> findByEmailAndPassword(String email, String password);

    
    



}


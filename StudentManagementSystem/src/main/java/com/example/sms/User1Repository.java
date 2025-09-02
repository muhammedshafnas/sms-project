package com.example.sms;



import org.springframework.data.jpa.repository.JpaRepository;


public interface User1Repository extends JpaRepository<User1, Integer>{
    User1 findByEmailAndPassword(String email, String password);
    User1 findByUsername(String username);
    User1 findByEmail(String email);

    
    



}
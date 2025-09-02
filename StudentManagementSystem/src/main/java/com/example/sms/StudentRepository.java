package com.example.sms;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<addStudent, Integer>{

    addStudent findByRegisternumber(String registernumber);
	boolean existsByRegisternumber(String registernumber);
	Optional<addStudent> findById(Long id);
	addStudent deleteById(Long id);

}

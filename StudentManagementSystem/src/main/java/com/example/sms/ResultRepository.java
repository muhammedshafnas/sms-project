package com.example.sms;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ResultRepository extends JpaRepository<addResult, Integer> {

	addResult findByRegisternumber(String registernumber);
	
}

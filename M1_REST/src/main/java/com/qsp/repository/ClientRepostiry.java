package com.qsp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qsp.entity.Client;

@Repository
public interface ClientRepostiry extends JpaRepository<Client, Integer> {
	
	boolean existsByEmail(String email);
	
	Optional<Client> findByEmail(String email);
	
	List<Client> findAllByActiveTrue();

}

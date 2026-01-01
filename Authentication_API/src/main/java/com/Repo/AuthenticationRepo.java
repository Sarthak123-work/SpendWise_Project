package com.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Entity.User;

@Repository
public interface AuthenticationRepo extends JpaRepository<User, Integer>{
	
	User findByEmail(String email);

}

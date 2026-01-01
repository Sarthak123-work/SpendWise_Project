package com.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Entity.User;

public interface UserRepo extends JpaRepository<User, Integer>{
	User findByEmail(String email);

}

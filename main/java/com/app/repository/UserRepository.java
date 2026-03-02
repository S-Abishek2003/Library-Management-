package com.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.entity.User;

public interface UserRepository extends JpaRepository<User, UUID> {

	 @Query("SELECT u FROM User u LEFT JOIN FETCH u.library WHERE u.email = :email")
	    Optional<User> findByEmail(@Param("email") String email);
    
    boolean existsByEmail(String email); 
}

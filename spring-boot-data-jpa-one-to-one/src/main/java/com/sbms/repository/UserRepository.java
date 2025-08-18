package com.sbms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sbms.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	
}

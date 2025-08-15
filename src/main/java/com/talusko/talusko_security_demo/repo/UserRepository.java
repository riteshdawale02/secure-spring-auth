package com.talusko.talusko_security_demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.talusko.talusko_security_demo.Entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users, Integer>{

    Users findByUsername(String username);
    
}

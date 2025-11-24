package com.mglessa.security_teste.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mglessa.security_teste.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {

}

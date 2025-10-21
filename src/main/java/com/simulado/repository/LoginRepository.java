package com.simulado.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.simulado.entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
	 Login findByUsername(String username);

}

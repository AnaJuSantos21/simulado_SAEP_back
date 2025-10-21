package com.simulado.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.simulado.entity.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {

}

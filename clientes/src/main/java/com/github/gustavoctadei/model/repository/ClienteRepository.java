package com.github.gustavoctadei.model.repository;

import com.github.gustavoctadei.model.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}

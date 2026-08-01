package com.biblioteca.api.repository;

import com.biblioteca.api.model.FichaTecnica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FichaTecnicaRepository extends JpaRepository<FichaTecnica, Long> {
}

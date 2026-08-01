package com.biblioteca.api.repository;

import com.biblioteca.api.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    // Query method: gera "WHERE autor_id = ?" e ainda devolve a página pronta,
    // com metadados de total de páginas/elementos.
    Page<Livro> findByAutorId(Long autorId, Pageable pageable);

    // Consulta customizada com JPQL (a linguagem de consulta orientada a
    // objetos do JPA, que enxerga entidades e atributos, não tabelas e colunas).
    @Query("SELECT l FROM Livro l WHERE l.preco <= :precoMaximo")
    List<Livro> buscarPorPrecoMaximo(@Param("precoMaximo") BigDecimal precoMaximo);
}

package com.biblioteca.api.repository;

import com.biblioteca.api.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * Ao estender JpaRepository<Autor, Long>, ganho de graça (sem escrever
 * nenhum SQL) métodos como save(), findById(), findAll(), deleteById(),
 * além de paginação e ordenação. O Spring Data JPA gera a implementação
 * dessa interface automaticamente em tempo de execução e a registra como
 * um bean, para eu poder injetá-la em qualquer Service.
 */
public interface AutorRepository extends JpaRepository<Autor, Long> {

    // Query method derivado do nome: o Spring Data lê "findByNomeContainingIgnoreCase"
    // e monta sozinho o SQL equivalente a "WHERE UPPER(nome) LIKE UPPER('%...%')".
    List<Autor> findByNomeContainingIgnoreCase(String nome);
}

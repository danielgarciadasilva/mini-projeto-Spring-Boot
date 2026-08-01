package com.biblioteca.api.service;

import com.biblioteca.api.dto.FichaTecnicaDTO;
import com.biblioteca.api.dto.LivroRequestDTO;
import com.biblioteca.api.dto.LivroResponseDTO;
import com.biblioteca.api.exception.ResourceNotFoundException;
import com.biblioteca.api.model.Autor;
import com.biblioteca.api.model.Categoria;
import com.biblioteca.api.model.FichaTecnica;
import com.biblioteca.api.model.Livro;
import com.biblioteca.api.repository.AutorRepository;
import com.biblioteca.api.repository.CategoriaRepository;
import com.biblioteca.api.repository.LivroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Esta é a camada Service mais "rica" do projeto: é aqui que os três
 * repositórios são combinados para montar um Livro completo (com autor e
 * categorias já existentes) a partir de um DTO simples com apenas ids.
 */
@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;

    public LivroService(LivroRepository livroRepository,
                         AutorRepository autorRepository,
                         CategoriaRepository categoriaRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public LivroResponseDTO salvar(LivroRequestDTO dto) {
        Autor autor = autorRepository.findById(dto.getAutorId())
                .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com id " + dto.getAutorId()));

        Livro livro = new Livro(dto.getTitulo(), dto.getPreco(), autor);

        if (dto.getCategoriaIds() != null) {
            Set<Categoria> categorias = dto.getCategoriaIds().stream()
                    .map(id -> categoriaRepository.findById(id)
                            .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada com id " + id)))
                    .collect(Collectors.toSet());
            livro.getCategorias().addAll(categorias);
        }

        FichaTecnicaDTO fichaDto = dto.getFichaTecnica();
        if (fichaDto != null) {
            FichaTecnica ficha = new FichaTecnica(fichaDto.getSinopse(), fichaDto.getNumeroPaginas(), fichaDto.getIsbn());
            // setFichaTecnica já cuida de ligar os dois lados da relação
            // (livro.fichaTecnica = ficha  E  ficha.livro = livro), o que é
            // importante porque o JPA não sincroniza isso sozinho: no
            // relacionamento bidirecional, sou eu quem garante que os dois
            // lados do objeto Java fiquem consistentes em memória.
            livro.setFichaTecnica(ficha);
        }

        Livro salvo = livroRepository.save(livro);
        return paraResponseDTO(salvo);
    }

    @Transactional(readOnly = true)
    public List<LivroResponseDTO> listarTodos() {
        return livroRepository.findAll().stream()
                .map(this::paraResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public LivroResponseDTO buscarPorId(Long id) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livro não encontrado com id " + id));
        return paraResponseDTO(livro);
    }

    @Transactional
    public void remover(Long id) {
        if (!livroRepository.existsById(id)) {
            throw new ResourceNotFoundException("Livro não encontrado com id " + id);
        }
        livroRepository.deleteById(id);
    }

    private LivroResponseDTO paraResponseDTO(Livro livro) {
        List<String> nomesCategorias = livro.getCategorias().stream()
                .map(Categoria::getNome)
                .collect(Collectors.toList());

        return new LivroResponseDTO(
                livro.getId(),
                livro.getTitulo(),
                livro.getPreco(),
                livro.getAutor().getNome(),
                nomesCategorias
        );
    }
}

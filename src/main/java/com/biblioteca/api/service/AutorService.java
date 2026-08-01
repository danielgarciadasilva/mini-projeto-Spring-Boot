package com.biblioteca.api.service;

import com.biblioteca.api.dto.AutorRequestDTO;
import com.biblioteca.api.dto.AutorResponseDTO;
import com.biblioteca.api.exception.ResourceNotFoundException;
import com.biblioteca.api.model.Autor;
import com.biblioteca.api.repository.AutorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @Service marca esta classe como um bean de "regra de negócio". Não existe
 * nenhuma diferença técnica entre @Service e @Component — o Spring trata as
 * duas exatamente da mesma forma internamente — mas usar @Service deixa
 * claro, para quem lê o código, qual é o papel da classe na arquitetura.
 *
 * A dependência do AutorRepository é recebida via injeção por construtor:
 * o Spring vê que o construtor pede um AutorRepository, procura no seu
 * contexto um bean desse tipo (a implementação que ele mesmo gerou para a
 * interface) e o injeta automaticamente ao criar o AutorService. Prefiro
 * injeção por construtor a injeção por campo (@Autowired direto no
 * atributo) porque: (1) o campo pode ser "final", garantindo que a
 * dependência nunca é nula depois de criado o objeto; (2) fica explícito,
 * só de olhar a assinatura do construtor, do que a classe depende; e (3)
 * facilita testar a classe isoladamente, passando um mock no construtor.
 */
@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    @Transactional
    public AutorResponseDTO salvar(AutorRequestDTO dto) {
        Autor autor = new Autor(dto.getNome(), dto.getNacionalidade());
        Autor salvo = autorRepository.save(autor);
        return paraResponseDTO(salvo);
    }

    @Transactional(readOnly = true)
    public List<AutorResponseDTO> listarTodos() {
        return autorRepository.findAll().stream()
                .map(this::paraResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public AutorResponseDTO buscarPorId(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com id " + id));
        return paraResponseDTO(autor);
    }

    @Transactional
    public AutorResponseDTO atualizar(Long id, AutorRequestDTO dto) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com id " + id));
        autor.setNome(dto.getNome());
        autor.setNacionalidade(dto.getNacionalidade());
        // Não preciso chamar autorRepository.save(autor) aqui: dentro de um
        // método @Transactional, uma entidade buscada pelo repository fica
        // "gerenciada" pelo Hibernate, que detecta a mudança nos campos e
        // gera o UPDATE sozinho ao final da transação (dirty checking).
        return paraResponseDTO(autor);
    }

    @Transactional
    public void remover(Long id) {
        if (!autorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Autor não encontrado com id " + id);
        }
        autorRepository.deleteById(id);
    }

    private AutorResponseDTO paraResponseDTO(Autor autor) {
        return new AutorResponseDTO(
                autor.getId(),
                autor.getNome(),
                autor.getNacionalidade(),
                autor.getLivros().size()
        );
    }
}

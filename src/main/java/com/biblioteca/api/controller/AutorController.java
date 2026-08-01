package com.biblioteca.api.controller;

import com.biblioteca.api.dto.AutorRequestDTO;
import com.biblioteca.api.dto.AutorResponseDTO;
import com.biblioteca.api.service.AutorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @RestController = @Controller + @ResponseBody: cada método devolve
 * diretamente um objeto Java que o Spring serializa para JSON (via
 * Jackson, incluído no starter-web), em vez de devolver o nome de uma
 * página HTML como faria um @Controller "puro" de aplicação MVC clássica.
 *
 * @RequestMapping("/api/autores") define o prefixo de rota comum a todos
 * os métodos desta classe.
 */
@RestController
@RequestMapping("/api/autores")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    // POST /api/autores -> 201 Created, seguindo a convenção REST de que
    // criar um recurso novo responde com o status 201, não 200.
    @PostMapping
    public ResponseEntity<AutorResponseDTO> criar(@Valid @RequestBody AutorRequestDTO dto) {
        AutorResponseDTO criado = autorService.salvar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    // GET /api/autores -> 200 OK com a lista
    @GetMapping
    public ResponseEntity<List<AutorResponseDTO>> listar() {
        return ResponseEntity.ok(autorService.listarTodos());
    }

    // GET /api/autores/{id} -> 200 OK, ou 404 (tratado pelo GlobalExceptionHandler)
    @GetMapping("/{id}")
    public ResponseEntity<AutorResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(autorService.buscarPorId(id));
    }

    // PUT /api/autores/{id} -> atualização completa do recurso
    @PutMapping("/{id}")
    public ResponseEntity<AutorResponseDTO> atualizar(@PathVariable Long id,
                                                        @Valid @RequestBody AutorRequestDTO dto) {
        return ResponseEntity.ok(autorService.atualizar(id, dto));
    }

    // DELETE /api/autores/{id} -> 204 No Content: sucesso, sem corpo de resposta
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        autorService.remover(id);
        return ResponseEntity.noContent().build();
    }
}

package ucsal.treinos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ucsal.treinos.dto.AlunoDTO;
import ucsal.treinos.service.AlunoService;

import java.util.List;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
public class AlunoController {

    private final AlunoService service;

    @GetMapping
    public List<AlunoDTO> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public AlunoDTO buscar(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlunoDTO criar(@RequestBody AlunoDTO dto) {
        return service.criar(dto);
    }

    @PutMapping("/{id}")
    public AlunoDTO atualizar(@PathVariable Integer id, @RequestBody AlunoDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/treinos/{treinoId}")
    public AlunoDTO associar(@PathVariable Integer id, @PathVariable Integer treinoId) {
        return service.associarTreino(id, treinoId);
    }

    @DeleteMapping("/{id}/treinos/{treinoId}")
    public AlunoDTO remover(@PathVariable Integer id, @PathVariable Integer treinoId) {
        return service.removerTreino(id, treinoId);
    }
}


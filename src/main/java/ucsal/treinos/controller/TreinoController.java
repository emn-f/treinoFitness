package ucsal.treinos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ucsal.treinos.dto.TreinoDTO;
import ucsal.treinos.dto.TreinoDTO;
import ucsal.treinos.service.TreinoService;

import java.util.List;

@RestController
@RequestMapping("/treinos")
@RequiredArgsConstructor
public class TreinoController {

	private final TreinoService service;

	@GetMapping
	public List<TreinoDTO> listar() {
		return service.listarTodos();
	}

	@GetMapping("/{id}")
	public TreinoDTO buscar(@PathVariable Integer id) {
		return service.buscarPorId(id);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public TreinoDTO criar(@RequestBody TreinoDTO dto) {
		return service.criar(dto);
	}

	@PutMapping("/{id}")
	public TreinoDTO atualizar(@PathVariable Integer id, @RequestBody TreinoDTO dto) {
		return service.atualizar(id, dto);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Integer id) {
		service.deletar(id);
		return ResponseEntity.noContent().build();
	}

	@PutMapping("/{id}/alunos/{alunoId}")
	public TreinoDTO associar(@PathVariable Integer id, @PathVariable Integer alunoId) {
		return service.associarAluno(id, alunoId);
	}

	@DeleteMapping("/{id}/alunos/{alunoId}")
	public TreinoDTO remover(@PathVariable Integer id, @PathVariable Integer alunoId) {
		return service.removerAluno(id, alunoId);
	}
}


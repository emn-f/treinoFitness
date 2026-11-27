package ucsal.treinos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ucsal.treinos.dto.AlunoDTO;
import ucsal.treinos.entity.Aluno;
import ucsal.treinos.entity.Treino;
import ucsal.treinos.repository.AlunoRepository;
import ucsal.treinos.repository.TreinoRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AlunoService {

	private final AlunoRepository alunoRepository;
	private final TreinoRepository treinoRepository;

	@Transactional(readOnly = true)
	public List<AlunoDTO> listarTodos() {
		return alunoRepository.findAll().stream().map(AlunoDTO::fromEntity).toList();
	}

	@Transactional(readOnly = true)
	public AlunoDTO buscarPorId(Integer id) {
		return alunoRepository.findById(id).map(AlunoDTO::fromEntity).orElse(null);
	}

	@Transactional
	public AlunoDTO criar(AlunoDTO dto) {
		Set<Treino> treinos = dto.treinoIds() != null
			? new HashSet<>(treinoRepository.findAllById(dto.treinoIds()))
			: new HashSet<>();
		Aluno aluno = dto.toEntity(treinos);
		return AlunoDTO.fromEntity(alunoRepository.save(aluno));
	}

	@Transactional
	public AlunoDTO atualizar(Integer id, AlunoDTO dto) {
		Aluno aluno = alunoRepository.findById(id).orElse(null);
		if (aluno == null) {
			return null;
		}
		aluno.setNome(dto.nome());
		aluno.setObjetivo(dto.objetivo());
		if (dto.treinoIds() != null) {
			aluno.setTreinos(new HashSet<>(treinoRepository.findAllById(dto.treinoIds())));
		}
		return AlunoDTO.fromEntity(alunoRepository.save(aluno));
	}

	@Transactional
	public void deletar(Integer id) {
		alunoRepository.deleteById(id);
	}

	@Transactional
	public AlunoDTO associarTreino(Integer alunoId, Integer treinoId) {
		Aluno aluno = alunoRepository.findById(alunoId).orElse(null);
		Treino treino = treinoRepository.findById(treinoId).orElse(null);
		if (aluno == null || treino == null) {
			return null;
		}
		aluno.getTreinos().add(treino);
		return AlunoDTO.fromEntity(alunoRepository.save(aluno));
	}

	@Transactional
	public AlunoDTO removerTreino(Integer alunoId, Integer treinoId) {
		Aluno aluno = alunoRepository.findById(alunoId).orElse(null);
		Treino treino = treinoRepository.findById(treinoId).orElse(null);
		if (aluno == null || treino == null) {
			return null;
		}
		aluno.getTreinos().remove(treino);
		return AlunoDTO.fromEntity(alunoRepository.save(aluno));
	}
}

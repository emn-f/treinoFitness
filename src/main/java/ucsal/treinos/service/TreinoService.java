package ucsal.treinos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ucsal.treinos.dto.TreinoDTO;
import ucsal.treinos.entity.Aluno;
import ucsal.treinos.entity.Treino;
import ucsal.treinos.repository.AlunoRepository;
import ucsal.treinos.repository.TreinoRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TreinoService {

	private final TreinoRepository treinoRepository;
	private final AlunoRepository alunoRepository;

	@Transactional(readOnly = true)
	public List<TreinoDTO> listarTodos() {
		return treinoRepository.findAll().stream().map(TreinoDTO::fromEntity).toList();
	}

	@Transactional(readOnly = true)
	public TreinoDTO buscarPorId(Integer id) {
		return treinoRepository.findById(id).map(TreinoDTO::fromEntity).orElse(null);
	}

	@Transactional
	public TreinoDTO criar(TreinoDTO dto) {
		Treino salvo = treinoRepository.save(dto.toEntity());
		if (dto.alunoIds() != null) {
			definirAlunos(salvo, dto.alunoIds());
		}
		return TreinoDTO.fromEntity(salvo);
	}

	@Transactional
	public TreinoDTO atualizar(Integer id, TreinoDTO dto) {
		Treino treino = treinoRepository.findById(id).orElse(null);
		if (treino == null) {
			return null;
		}
		treino.setDescricao(dto.descricao());
		treino.setDataInicio(dto.dataInicio());
		if (dto.alunoIds() != null) {
			definirAlunos(treino, dto.alunoIds());
		}
		return TreinoDTO.fromEntity(treinoRepository.save(treino));
	}

	@Transactional
	public void deletar(Integer id) {
		Treino treino = treinoRepository.findById(id).orElse(null);
		if (treino == null) {
			return;
		}
		for (Aluno aluno : new HashSet<>(treino.getAlunos())) {
			aluno.getTreinos().remove(treino);
		}
		treino.getAlunos().clear();
		treinoRepository.delete(treino);
	}

	@Transactional
	public TreinoDTO associarAluno(Integer treinoId, Integer alunoId) {
		Treino treino = treinoRepository.findById(treinoId).orElse(null);
		Aluno aluno = alunoRepository.findById(alunoId).orElse(null);
		if (treino == null || aluno == null) {
			return null;
		}
		aluno.getTreinos().add(treino);
		treino.getAlunos().add(aluno);
		return TreinoDTO.fromEntity(treino);
	}

	@Transactional
	public TreinoDTO removerAluno(Integer treinoId, Integer alunoId) {
		Treino treino = treinoRepository.findById(treinoId).orElse(null);
		Aluno aluno = alunoRepository.findById(alunoId).orElse(null);
		if (treino == null || aluno == null) {
			return null;
		}
		aluno.getTreinos().remove(treino);
		treino.getAlunos().remove(aluno);
		return TreinoDTO.fromEntity(treino);
	}

	private void definirAlunos(Treino treino, Set<Integer> ids) {
		List<Aluno> novos = alunoRepository.findAllById(ids);
		for (Aluno antigo : new HashSet<>(treino.getAlunos())) {
			antigo.getTreinos().remove(treino);
		}
		treino.getAlunos().clear();
		for (Aluno novo : novos) {
			novo.getTreinos().add(treino);
			treino.getAlunos().add(novo);
		}
	}
}

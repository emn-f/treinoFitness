package ucsal.treinos.dto;

import ucsal.treinos.entity.Aluno;
import ucsal.treinos.entity.Treino;

import java.util.Set;
import java.util.stream.Collectors;

public record AlunoDTO(
	Integer id,
	String nome,
	String objetivo,
	Set<Integer> treinoIds
) {
	public Aluno toEntity(Set<Treino> treinos) {
		Aluno aluno = new Aluno();
		aluno.setNome(nome);
		aluno.setObjetivo(objetivo);
		aluno.setTreinos(treinos);
		return aluno;
	}

	public static AlunoDTO fromEntity(Aluno aluno) {
		return new AlunoDTO(
			aluno.getId(),
			aluno.getNome(),
			aluno.getObjetivo(),
			aluno.getTreinos().stream().map(Treino::getId).collect(Collectors.toSet())
		);
	}
}

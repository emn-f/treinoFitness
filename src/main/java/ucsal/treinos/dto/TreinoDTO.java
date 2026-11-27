package ucsal.treinos.dto;

import ucsal.treinos.entity.Aluno;
import ucsal.treinos.entity.Treino;

import java.time.LocalDate;
import java.util.Set;
import java.util.stream.Collectors;

public record TreinoDTO(
	Integer id,
	String descricao,
	LocalDate dataInicio,
	Set<Integer> alunoIds
) {
	public Treino toEntity() {
		Treino treino = new Treino();
		treino.setDescricao(descricao);
		treino.setDataInicio(dataInicio);
		return treino;
	}

	public static TreinoDTO fromEntity(Treino treino) {
		return new TreinoDTO(
			treino.getId(),
			treino.getDescricao(),
			treino.getDataInicio(),
			treino.getAlunos().stream().map(Aluno::getId).collect(Collectors.toSet())
		);
	}
}

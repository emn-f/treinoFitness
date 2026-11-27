package ucsal.treinos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ucsal.treinos.entity.Treino;

@Repository
public interface TreinoRepository extends JpaRepository<Treino, Integer> {
}

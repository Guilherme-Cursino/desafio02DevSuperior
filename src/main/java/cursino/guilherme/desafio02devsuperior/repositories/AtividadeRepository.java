package cursino.guilherme.desafio02devsuperior.repositories;

import cursino.guilherme.desafio02devsuperior.entities.Atividade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AtividadeRepository extends JpaRepository<Atividade, Integer> {
}

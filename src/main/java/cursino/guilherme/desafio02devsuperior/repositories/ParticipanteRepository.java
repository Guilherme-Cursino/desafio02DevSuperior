package cursino.guilherme.desafio02devsuperior.repositories;

import cursino.guilherme.desafio02devsuperior.entities.Participante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParticipanteRepository extends JpaRepository<Participante, Integer> {
    Optional<Participante> findByEmail(String email);
}

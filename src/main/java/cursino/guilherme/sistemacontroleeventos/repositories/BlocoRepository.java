package cursino.guilherme.sistemacontroleeventos.repositories;

import cursino.guilherme.sistemacontroleeventos.entities.Bloco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlocoRepository extends JpaRepository<Bloco, Integer> {
}

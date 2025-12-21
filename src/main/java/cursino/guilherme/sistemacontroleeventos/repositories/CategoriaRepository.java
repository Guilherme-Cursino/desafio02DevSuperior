package cursino.guilherme.sistemacontroleeventos.repositories;

import cursino.guilherme.sistemacontroleeventos.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}

package cursino.guilherme.desafio02devsuperior.repositories;

import cursino.guilherme.desafio02devsuperior.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}

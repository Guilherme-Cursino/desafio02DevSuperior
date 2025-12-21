package cursino.guilherme.sistemacontroleeventos.repositories;

import cursino.guilherme.sistemacontroleeventos.entities.Categoria;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class CategoriaRepositoryTest {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Test
    void testFindAll() {
        List<Categoria> categorias = categoriaRepository.findAll();
        assertNotNull(categorias);
        assertEquals(2, categorias.size());
    }

    @Test
    void testFindById() {
        Optional<Categoria> categoria = categoriaRepository.findById(1);
        assertTrue(categoria.isPresent());
        assertEquals("Curso", categoria.get().getDescricao());
    }

    @Test
    void testSaveCategoria() {
        Categoria novaCategoria = new Categoria(null, "Workshop");
        Categoria savedCategoria = categoriaRepository.save(novaCategoria);

        assertNotNull(savedCategoria.getId());
        assertEquals("Workshop", savedCategoria.getDescricao());
    }

    @Test
    void testUpdateCategoria() {
        Optional<Categoria> categoriaOpt = categoriaRepository.findById(1);
        assertTrue(categoriaOpt.isPresent());

        Categoria categoria = categoriaOpt.get();
        categoria.setDescricao("Curso Avançado");
        Categoria updatedCategoria = categoriaRepository.save(categoria);

        assertEquals("Curso Avançado", updatedCategoria.getDescricao());
    }

    @Test
    void testDeleteCategoria() {
        Categoria novaCategoria = new Categoria(null, "Temp");
        Categoria savedCategoria = categoriaRepository.save(novaCategoria);
        Integer id = savedCategoria.getId();

        categoriaRepository.deleteById(id);

        Optional<Categoria> deletedCategoria = categoriaRepository.findById(id);
        assertFalse(deletedCategoria.isPresent());
    }

    @Test
    void testCategoriaWithAtividades() {
        Optional<Categoria> categoria = categoriaRepository.findById(1);
        assertTrue(categoria.isPresent());

        List<cursino.guilherme.sistemacontroleeventos.entities.Atividade> atividades = categoria.get().getAtividades();
        assertNotNull(atividades);
        assertFalse(atividades.isEmpty());
    }
}

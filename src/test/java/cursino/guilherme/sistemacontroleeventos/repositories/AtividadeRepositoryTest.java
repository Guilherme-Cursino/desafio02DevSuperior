package cursino.guilherme.sistemacontroleeventos.repositories;

import cursino.guilherme.sistemacontroleeventos.entities.Atividade;
import cursino.guilherme.sistemacontroleeventos.entities.Bloco;
import cursino.guilherme.sistemacontroleeventos.entities.Categoria;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class AtividadeRepositoryTest {

    @Autowired
    private AtividadeRepository atividadeRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Test
    void testFindAll() {
        List<Atividade> atividades = atividadeRepository.findAll();
        assertNotNull(atividades);
        assertEquals(2, atividades.size());
    }

    @Test
    void testFindById() {
        Optional<Atividade> atividade = atividadeRepository.findById(1);
        assertTrue(atividade.isPresent());
        assertEquals("Curso de HTML", atividade.get().getNome());
        assertEquals(80.0, atividade.get().getPreco());
    }

    @Test
    void testSaveAtividade() {
        Optional<Categoria> categoria = categoriaRepository.findById(1);
        assertTrue(categoria.isPresent());

        Atividade novaAtividade = new Atividade(null, "Curso de Python", "Aprenda Python", 120.0, categoria.get(),
                new ArrayList<>());
        Atividade savedAtividade = atividadeRepository.save(novaAtividade);

        assertNotNull(savedAtividade.getId());
        assertEquals("Curso de Python", savedAtividade.getNome());
        assertEquals(120.0, savedAtividade.getPreco());
    }

    @Test
    void testUpdateAtividade() {
        Optional<Atividade> atividadeOpt = atividadeRepository.findById(1);
        assertTrue(atividadeOpt.isPresent());

        Atividade atividade = atividadeOpt.get();
        atividade.setPreco(90.0);
        Atividade updatedAtividade = atividadeRepository.save(atividade);

        assertEquals(90.0, updatedAtividade.getPreco());
    }

    @Test
    void testDeleteAtividade() {
        Optional<Categoria> categoria = categoriaRepository.findById(1);
        assertTrue(categoria.isPresent());

        Atividade novaAtividade = new Atividade(null, "Temp", "Temp", 50.0, categoria.get(), new ArrayList<>());
        Atividade savedAtividade = atividadeRepository.save(novaAtividade);
        Integer id = savedAtividade.getId();

        atividadeRepository.deleteById(id);

        Optional<Atividade> deletedAtividade = atividadeRepository.findById(id);
        assertFalse(deletedAtividade.isPresent());
    }

    @Test
    void testAtividadeWithCategoria() {
        Optional<Atividade> atividade = atividadeRepository.findById(1);
        assertTrue(atividade.isPresent());

        Categoria categoria = atividade.get().getCategoria();
        assertNotNull(categoria);
        assertEquals("Curso", categoria.getDescricao());
    }

    @Test
    void testAtividadeWithBlocos() {
        Optional<Atividade> atividade = atividadeRepository.findById(1);
        assertTrue(atividade.isPresent());

        List<Bloco> blocos = atividade.get().getBlocos();
        assertNotNull(blocos);
        assertFalse(blocos.isEmpty());
    }

    @Test
    void testAtividadeWithParticipantes() {
        Optional<Atividade> atividade = atividadeRepository.findById(1);
        assertTrue(atividade.isPresent());

        var participantes = atividade.get().getParticipantes();
        assertNotNull(participantes);
        assertFalse(participantes.isEmpty());
    }
}

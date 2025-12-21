package cursino.guilherme.sistemacontroleeventos.repositories;

import cursino.guilherme.sistemacontroleeventos.entities.Atividade;
import cursino.guilherme.sistemacontroleeventos.entities.Bloco;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class BlocoRepositoryTest {

    @Autowired
    private BlocoRepository blocoRepository;

    @Autowired
    private AtividadeRepository atividadeRepository;

    @Test
    void testFindAll() {
        List<Bloco> blocos = blocoRepository.findAll();
        assertNotNull(blocos);
        assertEquals(3, blocos.size());
    }

    @Test
    void testFindById() {
        Optional<Bloco> bloco = blocoRepository.findById(1);
        assertTrue(bloco.isPresent());
        assertNotNull(bloco.get().getInicio());
        assertNotNull(bloco.get().getFim());
    }

    @Test
    void testSaveBloco() {
        Optional<Atividade> atividade = atividadeRepository.findById(1);
        assertTrue(atividade.isPresent());

        Instant inicio = Instant.parse("2024-01-15T08:00:00Z");
        Instant fim = Instant.parse("2024-01-15T12:00:00Z");

        Bloco novoBloco = new Bloco(null, inicio, fim, atividade.get());
        Bloco savedBloco = blocoRepository.save(novoBloco);

        assertNotNull(savedBloco.getId());
        assertEquals(inicio, savedBloco.getInicio());
        assertEquals(fim, savedBloco.getFim());
    }

    @Test
    void testUpdateBloco() {
        Optional<Bloco> blocoOpt = blocoRepository.findById(1);
        assertTrue(blocoOpt.isPresent());

        Bloco bloco = blocoOpt.get();
        Instant novoFim = Instant.parse("2024-01-15T13:00:00Z");
        bloco.setFim(novoFim);
        Bloco updatedBloco = blocoRepository.save(bloco);

        assertEquals(novoFim, updatedBloco.getFim());
    }

    @Test
    void testDeleteBloco() {
        Optional<Atividade> atividade = atividadeRepository.findById(1);
        assertTrue(atividade.isPresent());

        Instant inicio = Instant.now();
        Instant fim = inicio.plusSeconds(3600);

        Bloco novoBloco = new Bloco(null, inicio, fim, atividade.get());
        Bloco savedBloco = blocoRepository.save(novoBloco);
        Integer id = savedBloco.getId();

        blocoRepository.deleteById(id);

        Optional<Bloco> deletedBloco = blocoRepository.findById(id);
        assertFalse(deletedBloco.isPresent());
    }

    @Test
    void testBlocoWithAtividade() {
        Optional<Bloco> bloco = blocoRepository.findById(1);
        assertTrue(bloco.isPresent());

        Atividade atividade = bloco.get().getAtividade();
        assertNotNull(atividade);
        assertNotNull(atividade.getNome());
    }

    @Test
    void testBlocoInstantFields() {
        Optional<Bloco> bloco = blocoRepository.findById(1);
        assertTrue(bloco.isPresent());

        assertTrue(bloco.get().getInicio().isBefore(bloco.get().getFim()));
    }
}

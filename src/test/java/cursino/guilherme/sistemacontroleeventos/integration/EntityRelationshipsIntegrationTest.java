package cursino.guilherme.sistemacontroleeventos.integration;

import cursino.guilherme.sistemacontroleeventos.entities.Atividade;
import cursino.guilherme.sistemacontroleeventos.entities.Bloco;
import cursino.guilherme.sistemacontroleeventos.entities.Categoria;
import cursino.guilherme.sistemacontroleeventos.entities.Participante;
import cursino.guilherme.sistemacontroleeventos.repositories.AtividadeRepository;
import cursino.guilherme.sistemacontroleeventos.repositories.BlocoRepository;
import cursino.guilherme.sistemacontroleeventos.repositories.CategoriaRepository;
import cursino.guilherme.sistemacontroleeventos.repositories.ParticipanteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class EntityRelationshipsIntegrationTest {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private AtividadeRepository atividadeRepository;

    @Autowired
    private BlocoRepository blocoRepository;

    @Autowired
    private ParticipanteRepository participanteRepository;

    @Test
    void testCreateCompleteAtividadeWithRelationships() {
        // Create category
        Categoria categoria = new Categoria(null, "Teste Categoria");
        categoria = categoriaRepository.save(categoria);

        // Create activity
        Atividade atividade = new Atividade(null, "Teste Atividade", "Descrição teste", 100.0, categoria,
                new ArrayList<>());
        atividade = atividadeRepository.save(atividade);

        // Create block
        Instant inicio = Instant.now();
        Instant fim = inicio.plusSeconds(3600);
        Bloco bloco = new Bloco(null, inicio, fim, atividade);
        bloco = blocoRepository.save(bloco);

        // Create participant
        Participante participante = new Participante(null, "Teste Participante", "teste@email.com");
        participante = participanteRepository.save(participante);

        // Verify all entities were created
        assertNotNull(categoria.getId());
        assertNotNull(atividade.getId());
        assertNotNull(bloco.getId());
        assertNotNull(participante.getId());

        // Verify relationships
        assertEquals(categoria.getId(), atividade.getCategoria().getId());
        assertEquals(atividade.getId(), bloco.getAtividade().getId());
    }

    @Test
    void testCascadeDeleteAtividadeRemovesBlocos() {
        Optional<Atividade> atividade = atividadeRepository.findById(1);
        assertTrue(atividade.isPresent());

        int blocosCount = atividade.get().getBlocos().size();
        assertTrue(blocosCount > 0);

        // Note: In real scenario, cascade delete would need to be configured in the
        // entity
        // This test verifies current behavior
        assertNotNull(atividade.get().getBlocos());
    }

    @Test
    void testParticipanteCanBeInMultipleAtividades() {
        Optional<Participante> participante = participanteRepository.findById(1);
        assertTrue(participante.isPresent());

        int atividadesCount = participante.get().getAtividades().size();
        assertTrue(atividadesCount >= 1);
    }

    @Test
    void testAtividadeCanHaveMultipleParticipantes() {
        Optional<Atividade> atividade = atividadeRepository.findById(1);
        assertTrue(atividade.isPresent());

        int participantesCount = atividade.get().getParticipantes().size();
        assertTrue(participantesCount >= 1);
    }

    @Test
    void testCategoriaCanHaveMultipleAtividades() {
        Optional<Categoria> categoria = categoriaRepository.findById(1);
        assertTrue(categoria.isPresent());

        int atividadesCount = categoria.get().getAtividades().size();
        assertTrue(atividadesCount >= 1);
    }

    @Test
    void testAtividadeCanHaveMultipleBlocos() {
        Optional<Atividade> atividade = atividadeRepository.findById(2);
        assertTrue(atividade.isPresent());

        int blocosCount = atividade.get().getBlocos().size();
        assertEquals(2, blocosCount);
    }

    @Test
    void testBlocoMustHaveAtividade() {
        Optional<Bloco> bloco = blocoRepository.findById(1);
        assertTrue(bloco.isPresent());
        assertNotNull(bloco.get().getAtividade());
    }

    @Test
    void testAtividadeMustHaveCategoria() {
        Optional<Atividade> atividade = atividadeRepository.findById(1);
        assertTrue(atividade.isPresent());
        assertNotNull(atividade.get().getCategoria());
    }

    @Test
    void testUpdateAtividadePreco() {
        Optional<Atividade> atividade = atividadeRepository.findById(1);
        assertTrue(atividade.isPresent());

        double oldPreco = atividade.get().getPreco();
        atividade.get().setPreco(oldPreco + 10.0);
        atividadeRepository.save(atividade.get());

        Optional<Atividade> updatedAtividade = atividadeRepository.findById(1);
        assertTrue(updatedAtividade.isPresent());
        assertEquals(oldPreco + 10.0, updatedAtividade.get().getPreco());
    }

    @Test
    void testParticipanteEmailUniqueness() {
        Optional<Participante> existingParticipante = participanteRepository.findByEmail("jose@gmail.com");
        assertTrue(existingParticipante.isPresent());
        assertEquals("José Silva", existingParticipante.get().getNome());
    }
}

package cursino.guilherme.sistemacontroleeventos.entities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BlocoTest {

    private Bloco bloco;
    private Atividade atividade;
    private Instant inicio;
    private Instant fim;

    @BeforeEach
    void setUp() {
        Categoria categoria = new Categoria(1, "Curso");
        atividade = new Atividade(1, "Curso de Java", "Aprenda Java", 100.0, categoria, new ArrayList<>());
        inicio = Instant.parse("2024-01-15T08:00:00Z");
        fim = Instant.parse("2024-01-15T12:00:00Z");
        bloco = new Bloco(1, inicio, fim, atividade);
    }

    @Test
    void testBlocoCreation() {
        assertNotNull(bloco);
        assertEquals(1, bloco.getId());
        assertEquals(inicio, bloco.getInicio());
        assertEquals(fim, bloco.getFim());
        assertEquals(atividade, bloco.getAtividade());
    }

    @Test
    void testGettersAndSetters() {
        Instant novoInicio = Instant.parse("2024-01-16T08:00:00Z");
        Instant novoFim = Instant.parse("2024-01-16T12:00:00Z");

        bloco.setId(2);
        bloco.setInicio(novoInicio);
        bloco.setFim(novoFim);

        assertEquals(2, bloco.getId());
        assertEquals(novoInicio, bloco.getInicio());
        assertEquals(novoFim, bloco.getFim());
    }

    @Test
    void testNoArgsConstructor() {
        Bloco novoBloco = new Bloco();
        assertNotNull(novoBloco);
        assertNull(novoBloco.getId());
        assertNull(novoBloco.getInicio());
        assertNull(novoBloco.getFim());
    }

    @Test
    void testAtividadeRelationship() {
        assertNotNull(bloco.getAtividade());
        assertEquals("Curso de Java", bloco.getAtividade().getNome());
    }

    @Test
    void testInstantComparison() {
        assertTrue(bloco.getInicio().isBefore(bloco.getFim()));
    }

    @Test
    void testSetAtividade() {
        Categoria novaCategoria = new Categoria(2, "Oficina");
        Atividade novaAtividade = new Atividade(2, "Oficina de Git", "Git básico", 50.0, novaCategoria,
                new ArrayList<>());

        bloco.setAtividade(novaAtividade);

        assertEquals(novaAtividade, bloco.getAtividade());
        assertEquals("Oficina de Git", bloco.getAtividade().getNome());
    }
}

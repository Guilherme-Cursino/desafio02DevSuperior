package cursino.guilherme.sistemacontroleeventos.entities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AtividadeTest {

    private Atividade atividade;
    private Categoria categoria;

    @BeforeEach
    void setUp() {
        categoria = new Categoria(1, "Curso");
        atividade = new Atividade(1, "Curso de Java", "Aprenda Java", 100.0, categoria, new ArrayList<>());
    }

    @Test
    void testAtividadeCreation() {
        assertNotNull(atividade);
        assertEquals(1, atividade.getId());
        assertEquals("Curso de Java", atividade.getNome());
        assertEquals("Aprenda Java", atividade.getDescricao());
        assertEquals(100.0, atividade.getPreco());
        assertEquals(categoria, atividade.getCategoria());
    }

    @Test
    void testGettersAndSetters() {
        atividade.setId(2);
        atividade.setNome("Curso de Python");
        atividade.setDescricao("Aprenda Python");
        atividade.setPreco(150.0);

        Categoria novaCategoria = new Categoria(2, "Oficina");
        atividade.setCategoria(novaCategoria);

        assertEquals(2, atividade.getId());
        assertEquals("Curso de Python", atividade.getNome());
        assertEquals("Aprenda Python", atividade.getDescricao());
        assertEquals(150.0, atividade.getPreco());
        assertEquals(novaCategoria, atividade.getCategoria());
    }

    @Test
    void testBlocosListIsImmutable() {
        List<Bloco> blocos = atividade.getBlocos();
        assertTrue(blocos.isEmpty());

        // Verify that the returned list is immutable
        assertThrows(UnsupportedOperationException.class, () -> {
            blocos.add(new Bloco(1, Instant.now(), Instant.now(), atividade));
        });
    }

    @Test
    void testParticipantesSetIsImmutable() {
        var participantes = atividade.getParticipantes();
        assertTrue(participantes.isEmpty());

        // Verify that the returned set is immutable
        assertThrows(UnsupportedOperationException.class, () -> {
            participantes.add(new Participante(1, "João", "joao@email.com"));
        });
    }

    @Test
    void testNoArgsConstructor() {
        Atividade novaAtividade = new Atividade();
        assertNotNull(novaAtividade);
        assertNull(novaAtividade.getId());
        assertNull(novaAtividade.getNome());
    }

    @Test
    void testPrecoCanBeNull() {
        atividade.setPreco(null);
        assertNull(atividade.getPreco());
    }

    @Test
    void testCategoriaRelationship() {
        assertNotNull(atividade.getCategoria());
        assertEquals("Curso", atividade.getCategoria().getDescricao());
    }
}

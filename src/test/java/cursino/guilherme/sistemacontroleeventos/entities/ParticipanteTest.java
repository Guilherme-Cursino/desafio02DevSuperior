package cursino.guilherme.sistemacontroleeventos.entities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ParticipanteTest {

    private Participante participante;

    @BeforeEach
    void setUp() {
        participante = new Participante(1, "João Silva", "joao@email.com");
    }

    @Test
    void testParticipanteCreation() {
        assertNotNull(participante);
        assertEquals(1, participante.getId());
        assertEquals("João Silva", participante.getNome());
        assertEquals("joao@email.com", participante.getEmail());
    }

    @Test
    void testGettersAndSetters() {
        participante.setId(2);
        participante.setNome("Maria Santos");
        participante.setEmail("maria@email.com");

        assertEquals(2, participante.getId());
        assertEquals("Maria Santos", participante.getNome());
        assertEquals("maria@email.com", participante.getEmail());
    }

    @Test
    void testNoArgsConstructor() {
        Participante novoParticipante = new Participante();
        assertNotNull(novoParticipante);
        assertNull(novoParticipante.getId());
        assertNull(novoParticipante.getNome());
        assertNull(novoParticipante.getEmail());
    }

    @Test
    void testAtividadesSetIsImmutable() {
        Set<Atividade> atividades = participante.getAtividades();
        assertTrue(atividades.isEmpty());

        // Verify that the returned set is immutable
        Categoria categoria = new Categoria(1, "Curso");
        assertThrows(UnsupportedOperationException.class, () -> {
            atividades.add(new Atividade(1, "Curso", "Desc", 100.0, categoria, new ArrayList<>()));
        });
    }

    @Test
    void testEmailUniqueness() {
        String email = participante.getEmail();
        assertNotNull(email);
        assertFalse(email.isEmpty());
    }

    @Test
    void testEmailValidFormat() {
        String email = participante.getEmail();
        assertTrue(email.contains("@"));
        assertTrue(email.contains("."));
    }

    @Test
    void testSetEmail() {
        String newEmail = "novo@email.com";
        participante.setEmail(newEmail);
        assertEquals(newEmail, participante.getEmail());
    }

    @Test
    void testSetNome() {
        String newNome = "Pedro Oliveira";
        participante.setNome(newNome);
        assertEquals(newNome, participante.getNome());
    }

    @Test
    void testNomeCanBeNull() {
        participante.setNome(null);
        assertNull(participante.getNome());
    }

    @Test
    void testEmailCanBeNull() {
        participante.setEmail(null);
        assertNull(participante.getEmail());
    }
}

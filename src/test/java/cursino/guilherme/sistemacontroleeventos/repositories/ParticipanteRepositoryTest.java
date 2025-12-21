package cursino.guilherme.sistemacontroleeventos.repositories;

import cursino.guilherme.sistemacontroleeventos.entities.Participante;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class ParticipanteRepositoryTest {

    @Autowired
    private ParticipanteRepository participanteRepository;

    @Test
    void testFindAll() {
        List<Participante> participantes = participanteRepository.findAll();
        assertNotNull(participantes);
        assertEquals(4, participantes.size());
    }

    @Test
    void testFindById() {
        Optional<Participante> participante = participanteRepository.findById(1);
        assertTrue(participante.isPresent());
        assertEquals("José Silva", participante.get().getNome());
        assertEquals("jose@gmail.com", participante.get().getEmail());
    }

    @Test
    void testFindByEmail() {
        Optional<Participante> participante = participanteRepository.findByEmail("jose@gmail.com");
        assertTrue(participante.isPresent());
        assertEquals("José Silva", participante.get().getNome());
    }

    @Test
    void testFindByEmailNotFound() {
        Optional<Participante> participante = participanteRepository.findByEmail("naoexiste@gmail.com");
        assertFalse(participante.isPresent());
    }

    @Test
    void testSaveParticipante() {
        Participante novoParticipante = new Participante(null, "Ana Costa", "ana@gmail.com");
        Participante savedParticipante = participanteRepository.save(novoParticipante);

        assertNotNull(savedParticipante.getId());
        assertEquals("Ana Costa", savedParticipante.getNome());
        assertEquals("ana@gmail.com", savedParticipante.getEmail());
    }

    @Test
    void testUpdateParticipante() {
        Optional<Participante> participanteOpt = participanteRepository.findById(1);
        assertTrue(participanteOpt.isPresent());

        Participante participante = participanteOpt.get();
        participante.setNome("José Silva Junior");
        Participante updatedParticipante = participanteRepository.save(participante);

        assertEquals("José Silva Junior", updatedParticipante.getNome());
    }

    @Test
    void testDeleteParticipante() {
        Participante novoParticipante = new Participante(null, "Temp", "temp@gmail.com");
        Participante savedParticipante = participanteRepository.save(novoParticipante);
        Integer id = savedParticipante.getId();

        participanteRepository.deleteById(id);

        Optional<Participante> deletedParticipante = participanteRepository.findById(id);
        assertFalse(deletedParticipante.isPresent());
    }

    @Test
    void testEmailUniquenessConstraint() {
        Participante participante1 = new Participante(null, "Pessoa 1", "duplicado@gmail.com");
        participanteRepository.save(participante1);

        Participante participante2 = new Participante(null, "Pessoa 2", "duplicado@gmail.com");

        assertThrows(DataIntegrityViolationException.class, () -> {
            participanteRepository.saveAndFlush(participante2);
        });
    }

    @Test
    void testParticipanteWithAtividades() {
        Optional<Participante> participante = participanteRepository.findById(1);
        assertTrue(participante.isPresent());

        var atividades = participante.get().getAtividades();
        assertNotNull(atividades);
        assertFalse(atividades.isEmpty());
    }
}

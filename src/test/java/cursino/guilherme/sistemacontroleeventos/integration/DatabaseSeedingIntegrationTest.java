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

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class DatabaseSeedingIntegrationTest {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private AtividadeRepository atividadeRepository;

    @Autowired
    private BlocoRepository blocoRepository;

    @Autowired
    private ParticipanteRepository participanteRepository;

    @Test
    void testCategoriasAreSeeded() {
        List<Categoria> categorias = categoriaRepository.findAll();
        assertEquals(2, categorias.size());

        assertTrue(categorias.stream().anyMatch(c -> c.getDescricao().equals("Curso")));
        assertTrue(categorias.stream().anyMatch(c -> c.getDescricao().equals("Oficina")));
    }

    @Test
    void testAtividadesAreSeeded() {
        List<Atividade> atividades = atividadeRepository.findAll();
        assertEquals(2, atividades.size());

        Optional<Atividade> cursoHTML = atividades.stream()
                .filter(a -> a.getNome().equals("Curso de HTML"))
                .findFirst();
        assertTrue(cursoHTML.isPresent());
        assertEquals(80.0, cursoHTML.get().getPreco());
        assertEquals("Aprenda HTML de forma prática", cursoHTML.get().getDescricao());

        Optional<Atividade> oficinaGitHub = atividades.stream()
                .filter(a -> a.getNome().equals("Oficina de GitHub"))
                .findFirst();
        assertTrue(oficinaGitHub.isPresent());
        assertEquals(50.0, oficinaGitHub.get().getPreco());
    }

    @Test
    void testBlocosAreSeeded() {
        List<Bloco> blocos = blocoRepository.findAll();
        assertEquals(3, blocos.size());

        // Verify that all blocos have valid timestamps
        blocos.forEach(bloco -> {
            assertNotNull(bloco.getInicio());
            assertNotNull(bloco.getFim());
            assertTrue(bloco.getInicio().isBefore(bloco.getFim()));
        });
    }

    @Test
    void testParticipantesAreSeeded() {
        List<Participante> participantes = participanteRepository.findAll();
        assertEquals(4, participantes.size());

        assertTrue(participantes.stream().anyMatch(p -> p.getEmail().equals("jose@gmail.com")));
        assertTrue(participantes.stream().anyMatch(p -> p.getEmail().equals("tiago@gmail.com")));
        assertTrue(participantes.stream().anyMatch(p -> p.getEmail().equals("maria@gmail.com")));
        assertTrue(participantes.stream().anyMatch(p -> p.getEmail().equals("teresa@gmail.com")));
    }

    @Test
    void testAtividadesCategoriaRelationships() {
        List<Atividade> atividades = atividadeRepository.findAll();

        for (Atividade atividade : atividades) {
            assertNotNull(atividade.getCategoria());
            assertNotNull(atividade.getCategoria().getDescricao());
        }

        // Verify specific relationships
        Optional<Atividade> cursoHTML = atividadeRepository.findById(1);
        assertTrue(cursoHTML.isPresent());
        assertEquals("Curso", cursoHTML.get().getCategoria().getDescricao());

        Optional<Atividade> oficinaGitHub = atividadeRepository.findById(2);
        assertTrue(oficinaGitHub.isPresent());
        assertEquals("Oficina", oficinaGitHub.get().getCategoria().getDescricao());
    }

    @Test
    void testBlocosAtividadeRelationships() {
        List<Bloco> blocos = blocoRepository.findAll();

        for (Bloco bloco : blocos) {
            assertNotNull(bloco.getAtividade());
            assertNotNull(bloco.getAtividade().getNome());
        }
    }

    @Test
    void testAtividadeParticipanteRelationships() {
        // Verify Curso de HTML has 3 participants
        Optional<Atividade> cursoHTML = atividadeRepository.findById(1);
        assertTrue(cursoHTML.isPresent());
        assertEquals(3, cursoHTML.get().getParticipantes().size());

        // Verify Oficina de GitHub has 3 participants
        Optional<Atividade> oficinaGitHub = atividadeRepository.findById(2);
        assertTrue(oficinaGitHub.isPresent());
        assertEquals(3, oficinaGitHub.get().getParticipantes().size());
    }

    @Test
    void testParticipanteAtividadeRelationships() {
        // José Silva should be in 2 activities
        Optional<Participante> jose = participanteRepository.findByEmail("jose@gmail.com");
        assertTrue(jose.isPresent());
        assertEquals(2, jose.get().getAtividades().size());

        // Maria do Rosário should be in 2 activities
        Optional<Participante> maria = participanteRepository.findByEmail("maria@gmail.com");
        assertTrue(maria.isPresent());
        assertEquals(2, maria.get().getAtividades().size());

        // Tiago Faria should be in 1 activity
        Optional<Participante> tiago = participanteRepository.findByEmail("tiago@gmail.com");
        assertTrue(tiago.isPresent());
        assertEquals(1, tiago.get().getAtividades().size());

        // Teresa Silva should be in 1 activity
        Optional<Participante> teresa = participanteRepository.findByEmail("teresa@gmail.com");
        assertTrue(teresa.isPresent());
        assertEquals(1, teresa.get().getAtividades().size());
    }

    @Test
    void testCategoriaAtividadesBidirectionalRelationship() {
        Optional<Categoria> cursoCat = categoriaRepository.findById(1);
        assertTrue(cursoCat.isPresent());

        List<Atividade> atividadesCurso = cursoCat.get().getAtividades();
        assertEquals(1, atividadesCurso.size());
        assertEquals("Curso de HTML", atividadesCurso.get(0).getNome());

        Optional<Categoria> oficinaCat = categoriaRepository.findById(2);
        assertTrue(oficinaCat.isPresent());

        List<Atividade> atividadesOficina = oficinaCat.get().getAtividades();
        assertEquals(1, atividadesOficina.size());
        assertEquals("Oficina de GitHub", atividadesOficina.get(0).getNome());
    }

    @Test
    void testAtividadeBlocosBidirectionalRelationship() {
        Optional<Atividade> cursoHTML = atividadeRepository.findById(1);
        assertTrue(cursoHTML.isPresent());
        assertEquals(1, cursoHTML.get().getBlocos().size());

        Optional<Atividade> oficinaGitHub = atividadeRepository.findById(2);
        assertTrue(oficinaGitHub.isPresent());
        assertEquals(2, oficinaGitHub.get().getBlocos().size());
    }
}

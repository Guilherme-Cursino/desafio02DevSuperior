package cursino.guilherme.sistemacontroleeventos.entities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CategoriaTest {

    private Categoria categoria;

    @BeforeEach
    void setUp() {
        categoria = new Categoria(1, "Curso");
    }

    @Test
    void testCategoriaCreation() {
        assertNotNull(categoria);
        assertEquals(1, categoria.getId());
        assertEquals("Curso", categoria.getDescricao());
    }

    @Test
    void testGettersAndSetters() {
        categoria.setId(2);
        categoria.setDescricao("Oficina");

        assertEquals(2, categoria.getId());
        assertEquals("Oficina", categoria.getDescricao());
    }

    @Test
    void testNoArgsConstructor() {
        Categoria novaCategoria = new Categoria();
        assertNotNull(novaCategoria);
        assertNull(novaCategoria.getId());
        assertNull(novaCategoria.getDescricao());
    }

    @Test
    void testAtividadesListIsImmutable() {
        List<Atividade> atividades = categoria.getAtividades();
        assertTrue(atividades.isEmpty());

        // Verify that the returned list is immutable
        assertThrows(UnsupportedOperationException.class, () -> {
            atividades.add(new Atividade(1, "Curso de Java", "Desc", 100.0, categoria, new ArrayList<>()));
        });
    }

    @Test
    void testDescricaoCanBeUpdated() {
        String oldDescricao = categoria.getDescricao();
        categoria.setDescricao("Workshop");

        assertNotEquals(oldDescricao, categoria.getDescricao());
        assertEquals("Workshop", categoria.getDescricao());
    }

    @Test
    void testCategoriaWithEmptyDescription() {
        categoria.setDescricao("");
        assertEquals("", categoria.getDescricao());
    }

    @Test
    void testCategoriaWithNullDescription() {
        categoria.setDescricao(null);
        assertNull(categoria.getDescricao());
    }
}

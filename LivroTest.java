import org.junit.Test;
import static org.junit.Assert.*;

public class LivroTest {

    @Test
    public void testLivroDisponibilidade() {
        Autor autor = new Autor("Jess", "Brasileira");
        Livro livro1 = new Livro("Java Basico", autor, "tecnologia", true);
        Livro livro2 = new Livro("Java Avancado", autor, "tecnologia", false);

        assertTrue(livro1.estaDisponivel());
        assertFalse(livro2.estaDisponivel());
    }
}
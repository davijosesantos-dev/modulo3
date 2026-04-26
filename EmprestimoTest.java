package com.mycompany.app;

import org.junit.Test;
import java.util.Date;
import static org.junit.Assert.*;

public class EmprestimoTest {

    @Test
    public void testCriacaoEmprestimo() {
        Date dataRetirada = new Date();
        Date dataDevolucao = new Date();

        Livro livro = new Livro("Java Basics", new Autor("Alan Turing", "Ingles"), "Tecnologia", true);
        Usuario usuario = new Usuario("Gabriel", 21);

        Emprestimo emp = new Emprestimo(dataRetirada, dataDevolucao, usuario, livro);

        assertEquals(usuario, emp.getUsuario());
        assertEquals(livro, emp.getLivro());
    }
}
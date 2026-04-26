package com.mycompany.app;

import org.junit.Test;
import static org.junit.Assert.*;

public class AutorTest {

    @Test
    public void testCriacaoAutor() {
        Autor autor = new Autor("Jess", "Brasileira");

        assertEquals("Jess", autor.getNome());
        assertEquals("Brasileira", autor.getNacionalidade());
    }
}
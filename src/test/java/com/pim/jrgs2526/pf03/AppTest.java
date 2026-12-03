package com.pim.jrgs2526.pf03;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Unit test for simple App.
 */
public class AppTest {

    // Union de los test de aprobado y suspendido usano un unico metodo similar
    @ParameterizedTest
    @CsvSource ({
            "6, 1", // Test casos aprobados
            "2, -1" // Test casos suspendidos
    })
    public void testCalcularNota(int nota, int esperado) {
        App main = new App();
        int resultado = main.calcularNota(nota);
        Assertions.assertEquals(esperado, resultado);
    }

    //Test para pruebas de error e invalidas
    @ParameterizedTest
    @ValueSource(
            ints ={63,-1,11}
    )
    public void testCalcularError(int notaErronea) {
        App main = new App();
        try{
            main.calcularNota(notaErronea);
        } catch (IllegalArgumentException e){
            Assertions.assertEquals("Error al calcular nota", e.getMessage());
            return;
        }
        Assertions.fail();
    }

   /**
    * Original
   @Test
    public void testCalcularAprobado() {
        App main = new App();
        int resultado = main.calcularNota(6);
        Assertions.assertEquals(1, resultado);
    }

    @Test
    public void testCalcularSuspenso() {
        App main = new App();
        int resultado = main.calcularNota(2);
        Assertions.assertEquals(-1, resultado);
    }

    @Test
    public void testCalcularError() {
        App main = new App();
        try {
            int resultado = main.calcularNota(63);
        }
        catch (IllegalArgumentException e) {
            Assertions.assertEquals("Error al calcular nota", e.getMessage());
            return;
        }
        Assertions.fail();
    }
    **/
}

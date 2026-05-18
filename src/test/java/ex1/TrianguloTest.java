package ex1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TrianguloTest {

    @Test
    void testEscalenoValido() {
        assertEquals("Escaleno", Triangulo.classificar(3, 4, 5));
    }

    @Test
    void testEquilateroValido() {
        assertEquals("Equilátero", Triangulo.classificar(3, 3, 3));
    }

    @Test
    void testIsoscelesValidoPermutacao1() {
        assertEquals("Isósceles", Triangulo.classificar(5, 5, 3));
    }

    @Test
    void testIsoscelesValidoPermutacao2() {
        assertEquals("Isósceles", Triangulo.classificar(5, 3, 5));
    }

    @Test
    void testIsoscelesValidoPermutacao3() {
        assertEquals("Isósceles", Triangulo.classificar(3, 5, 5));
    }

    @Test
    void testValorZero() {
        assertEquals("Inválido", Triangulo.classificar(0, 4, 5));
    }

    @Test
    void testValorNegativo() {
        assertEquals("Inválido", Triangulo.classificar(-1, 4, 5));
    }

    @Test
    void testSomaDoisLadosIgualTerceiroPermutacao1() {
        assertEquals("Inválido", Triangulo.classificar(3, 4, 7));
    }

    @Test
    void testSomaDoisLadosIgualTerceiroPermutacao2() {
        assertEquals("Inválido", Triangulo.classificar(3, 7, 4));
    }

    @Test
    void testSomaDoisLadosIgualTerceiroPermutacao3() {
        assertEquals("Inválido", Triangulo.classificar(7, 3, 4));
    }

    @Test
    void testSomaDoisLadosMenorTerceiroPermutacao1() {
        assertEquals("Inválido", Triangulo.classificar(2, 3, 6));
    }

    @Test
    void testSomaDoisLadosMenorTerceiroPermutacao2() {
        assertEquals("Inválido", Triangulo.classificar(2, 6, 3));
    }

    @Test
    void testSomaDoisLadosMenorTerceiroPermutacao3() {
        assertEquals("Inválido", Triangulo.classificar(6, 2, 3));
    }

    @Test
    void testTresValoresZero() {
        assertEquals("Inválido", Triangulo.classificar(0, 0, 0));
    }
}

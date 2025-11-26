package p12pruebas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TableroTest {
    @Test
    void testColocarBarco() {
        Tablero t = new Tablero('~');
        t.colocarBarco(0, 0, 3, true, 'B');   
        assertEquals('B', t.getCasilla(0, 0));
        assertEquals('B', t.getCasilla(0, 1));
        assertEquals('B', t.getCasilla(0, 2));
        assertEquals('~', t.getCasilla(0, 3)); 
    }

    @Test
    void testEsCoordenadaValida() {
        Tablero t = new Tablero('~');
        assertTrue(t.esCoordenadaValida(0, 0));
        assertTrue(t.esCoordenadaValida(9, 9));
        assertFalse(t.esCoordenadaValida(-1, 0));
        assertFalse(t.esCoordenadaValida(0, 10));
        assertFalse(t.esCoordenadaValida(10, 0));
    }

    @Test
    void testGetCasilla() {
        Tablero t = new Tablero('~');
        t.marcarCasilla(5, 5, 'X');
        assertEquals('X', t.getCasilla(5, 5));
        assertEquals('~', t.getCasilla(0, 0));
    }

    @Test
    void testGetEstadoTablero() {
        Tablero t = new Tablero('~');
        char[][] matriz = t.getEstadoTablero();
        assertNotNull(matriz);
        assertEquals(10, matriz.length);
        assertEquals(10, matriz[0].length);
    }

    @Test
    void testMarcarCasilla() {
        Tablero t = new Tablero('~');
        t.marcarCasilla(1, 1, 'O');
        assertEquals('O', t.getCasilla(1, 1));
    }

    @Test
    void testPuedeColocar() {
        Tablero t = new Tablero('~');
        assertTrue(t.puedeColocar(0, 0, 5, true));
        assertFalse(t.puedeColocar(0, 8, 3, true));
        assertFalse(t.puedeColocar(8, 0, 3, false));
        t.colocarBarco(5, 5, 1, true, 'B');
        assertFalse(t.puedeColocar(5, 5, 2, true)); 
    }
}

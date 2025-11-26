package p12pruebas;

import org.junit.jupiter.api.Test;
import java.awt.Color;
import static org.junit.jupiter.api.Assertions.*;

public class BarcoTest {
    @Test
    void testCreacion() {
        Barco barco = new Barco("TEST", 3, 'T');
        assertEquals("TEST", barco.getNombre());
        assertEquals(3, barco.getLongitud());
        assertEquals('T', barco.getSimbolo());
    }
    
    @Test
    void testEstaHundido() {
        Barco barco = new Barco("TEST", 1, 'T');
        barco.recibirImpacto();
        assertTrue(barco.estaHundido());
    }

    @Test
    void testGetColorPorTipo() {
        assertEquals(new Color(139, 69, 19), Barco.getColorPorTipo('P')); 
        assertEquals(new Color(46, 139, 87), Barco.getColorPorTipo('S'));
        assertEquals(Color.GRAY, Barco.getColorPorTipo('X')); 
    }

    @Test
    void testGetLongitud() {
        Barco barco = new Barco("A", 4, 'A');
        assertEquals(4, barco.getLongitud());
    }

    @Test
    void testGetNombre() {
        Barco barco = new Barco("Crucero", 3, 'C');
        assertEquals("Crucero", barco.getNombre());
    }

    @Test
    void testGetSimbolo() {
        Barco barco = new Barco("B", 1, 'B');
        assertEquals('B', barco.getSimbolo());
    }

    @Test
    void testRecibirImpacto() {
        Barco barco = new Barco("TEST", 2, 'T');
        assertFalse(barco.estaHundido());
        barco.recibirImpacto(); 
        assertFalse(barco.estaHundido());
        barco.recibirImpacto(); 
        assertTrue(barco.estaHundido());
    }
}

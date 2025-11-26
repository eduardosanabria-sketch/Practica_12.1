package p12pruebas;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class InterfazGraficaTest {
    @Test
    void testInicializacion() {
        InterfazGrafica gui = new InterfazGrafica();
        assertNotNull(gui);
        assertTrue(gui.isVisible());
        gui.dispose(); 
    }
}

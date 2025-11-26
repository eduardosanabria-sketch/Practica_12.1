package p12pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import org.junit.jupiter.api.Test;

public class InterfazConsolaTest {

    @Test
    void testPedirCoordenadas() {
        String input = "5,5\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        InterfazConsola consola = new InterfazConsola();
        int[] coords = consola.pedirCoordenadas();

        assertEquals(5, coords[0]);
        assertEquals(5, coords[1]);
    }

    @Test
    void testPedirDireccionIP() {
        String input = "192.168.1.50\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        
        InterfazConsola consola = new InterfazConsola();
        String ip = consola.pedirDireccionIP();
        
        assertEquals("192.168.1.50", ip);
    }

    @Test
    void testPedirEntrada() {

    }

    @Test
    void testPedirModoJuego() {
        String input = "1\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        InterfazConsola consola = new InterfazConsola();
        int modo = consola.pedirModoJuego();   
        assertEquals(1, modo);
    }
}

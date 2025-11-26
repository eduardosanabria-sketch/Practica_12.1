package p12pruebas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

public class ConexionRedTest {
@Test
    void testFlujoConexion() {
        new Thread(() -> {
            try (ConexionRed servidor = new ConexionRed()) {
                servidor.iniciarComoServidor();
                String msg = servidor.recibir();
                assertEquals("HOLA", msg);
                servidor.enviar("MUNDO");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        try (ConexionRed cliente = new ConexionRed()) {
            cliente.iniciarComoCliente("localhost");
            cliente.enviar("HOLA");
            String respuesta = cliente.recibir();
            assertEquals("MUNDO", respuesta);
        } catch (Exception e) {
            fail("Falló la conexión de red: " + e.getMessage());
        }
    }
}

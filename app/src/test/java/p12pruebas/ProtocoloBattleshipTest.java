package p12pruebas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProtocoloBattleshipTest {

    @Test
    void testConstruirMensajeDisparo() {
        int x = 3;
        int y = 4;
        String esperado = "DISPARAR|3,4";

        String resultado = ProtocoloBattleship.construirMensajeDisparo(x, y);

        assertEquals(esperado, resultado);
    }

    @Test
    void testConstruirMensajeResultado() {
        String esperadoFallo = "FALLO|1,1";
        String resultadoFallo = ProtocoloBattleship.construirMensajeResultado(
            ProtocoloBattleship.FALLO, 1, 1, null
        );
        assertEquals(esperadoFallo, resultadoFallo);

        String esperadoImpacto = "IMPACTO|2,3";
        String resultadoImpacto = ProtocoloBattleship.construirMensajeResultado(
            ProtocoloBattleship.IMPACTO, 2, 3, null
        );
        assertEquals(esperadoImpacto, resultadoImpacto);

        String esperadoHundido = "HUNDIDO|4,5|DESTRUCTOR";
        String resultadoHundido = ProtocoloBattleship.construirMensajeResultado(
            ProtocoloBattleship.HUNDIDO, 4, 5, "DESTRUCTOR"
        );
        assertEquals(esperadoHundido, resultadoHundido);
    }

    @Test
    void testParsearMensaje() {
        String msgDisparo = "DISPARAR|7,8";
        ProtocoloBattleship.Mensaje parsedMsg1 = ProtocoloBattleship.parsearMensaje(msgDisparo);
        
        assertEquals(ProtocoloBattleship.DISPARAR, parsedMsg1.comando);
        assertEquals(7, parsedMsg1.x);
        assertEquals(8, parsedMsg1.y);
        assertNull(parsedMsg1.tipoBarco);

        String msgHundido = "HUNDIDO|2,2|CRUCERO";
        ProtocoloBattleship.Mensaje parsedMsg2 = ProtocoloBattleship.parsearMensaje(msgHundido);
        
        assertEquals(ProtocoloBattleship.HUNDIDO, parsedMsg2.comando);
        assertEquals(2, parsedMsg2.x);
        assertEquals(2, parsedMsg2.y);
        assertEquals("CRUCERO", parsedMsg2.tipoBarco);

        String msgListo = "LISTO";
        ProtocoloBattleship.Mensaje parsedMsg3 = ProtocoloBattleship.parsearMensaje(msgListo);
        
        assertEquals(ProtocoloBattleship.LISTO, parsedMsg3.comando);
        assertEquals(-1, parsedMsg3.x);
        assertEquals(-1, parsedMsg3.y);
        assertNull(parsedMsg3.tipoBarco);

        assertThrows(IllegalArgumentException.class, () -> {
            ProtocoloBattleship.parsearMensaje("DISPARAR|A,B");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            ProtocoloBattleship.parsearMensaje(null);
        });
    }
}

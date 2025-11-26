package p12pruebas;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

public class BattleshipP2PTest {
 @Test
    void testInstanciacion() {
        BattleshipP2P juego = new BattleshipP2P();
        assertNotNull(juego);
    }
}

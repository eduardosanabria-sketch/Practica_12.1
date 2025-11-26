package p12pruebas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class JuegoBattleshipTest {
    @Test
    void testColocarBarcosAutomaticamente() {
        JuegoBattleship juego = new JuegoBattleship();
        juego.colocarBarcosAutomaticamente();
        char[][] tablero = juego.getTableroPropio();
        int celdasOcupadas = 0;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (tablero[i][j] != '~') celdasOcupadas++;
            }
        }
        assertEquals(17, celdasOcupadas);
    }


    @Test
    void testRecibirDisparo() {
        JuegoBattleship juego = new JuegoBattleship();
        assertEquals(JuegoBattleship.ResultadoDisparo.ERROR, juego.recibirDisparo(-1, -1));
        boolean aguaEncontrada = false;
        for(int i=0; i<10; i++) {
            if(juego.recibirDisparo(i, 0) == JuegoBattleship.ResultadoDisparo.AGUA) {
                aguaEncontrada = true;
                break;
            }
        }
        assertTrue(aguaEncontrada);
    }

    @Test
    void testRegistrarEnEnemigo() {
        JuegoBattleship juego = new JuegoBattleship();
        juego.registrarEnEnemigo(5, 5, true); 
        juego.registrarEnEnemigo(5, 6, false); 
        
        char[][] enemigo = juego.getTableroEnemigo();
        assertEquals('X', enemigo[5][5]);
        assertEquals('O', enemigo[5][6]);
    }

    @Test
    void testTodosHundidos() {
        JuegoBattleship juego = new JuegoBattleship();
        assertFalse(juego.todosHundidos()); 
    }

    @Test
    void testYaDisparado() {
        JuegoBattleship juego = new JuegoBattleship();
        assertFalse(juego.yaDisparado(1, 1));
        juego.registrarEnEnemigo(1, 1, false);
        assertTrue(juego.yaDisparado(1, 1));
    }
}

package p12pruebas; 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class JuegoBattleshipTest {

    private JuegoBattleship juego;

    @BeforeEach
    void setUp() {
        juego = new JuegoBattleship();
    }


    @Test
    void testRecibirDisparo_EnTableroVacio() {
        assertFalse(juego.recibirDisparo(0, 0), "Disparar en (0,0) en un tablero vacío debe ser fallo.");
        assertFalse(juego.recibirDisparo(5, 5), "Disparar en (5,5) en un tablero vacío debe ser fallo.");
    }

    @Test
    void testObtenerTipoBarcoEn_EnTableroVacio() {
        assertEquals("DESCONOCIDO", juego.obtenerTipoBarcoEn(0, 0));
        assertEquals("DESCONOCIDO", juego.obtenerTipoBarcoEn(9, 9));
    }

    @Test
    void testEstadoInicial_BarcosNoHundidos() {
        assertFalse(juego.estaBarcoHundido("DESTRUCTOR"), "Un Destructor no debe estar hundido al inicio.");
        assertFalse(juego.todosBarcosHundidos(), "No todos los barcos deben estar hundidos al inicio.");
    }

    @Test
    void testLogicaDelTableroEnemigo_RegistrarImpacto() {
        assertFalse(juego.yaDisparado(1, 1), "No se debería haber disparado en (1,1) al inicio.");
        
        juego.registrarImpacto(1, 1); 
        
        assertTrue(juego.yaDisparado(1, 1), "Se debería marcar (1,1) como disparado.");
    }

    @Test
    void testLogicaDelTableroEnemigo_RegistrarFallo() {
        assertFalse(juego.yaDisparado(2, 2), "No se debería haber disparado en (2,2) al inicio.");
        
        juego.registrarFallo(2, 2); 
        
        assertTrue(juego.yaDisparado(2, 2), "Se debería marcar (2,2) como disparado.");
    }

    @Test
    void testLogicaDelTableroEnemigo_YaDisparado() {
        assertFalse(juego.yaDisparado(3, 3));
        juego.registrarImpacto(3, 3);
        assertTrue(juego.yaDisparado(3, 3));

        assertFalse(juego.yaDisparado(4, 4));
        juego.registrarFallo(4, 4);
        assertTrue(juego.yaDisparado(4, 4));
    }
}
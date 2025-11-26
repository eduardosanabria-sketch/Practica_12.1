package p12pruebas;

public interface IVistaJuego {
void mostrarMensaje(String msg);
void actualizarVistas(char[][] propio, char[][] enemigo);
void VincularControlador(BattleshipP2P controlador);
int pedirModoJuego();
String pedirDireccionIP();
void cerrar();
}

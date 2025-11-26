package p12pruebas;

import java.io.IOException;
import java.util.Scanner;

public class BattleshipP2P {
    private JuegoBattleship juego;
    private ConexionRed red;
    private IVistaJuego vista;
    
    private boolean esMiTurno; 
    private boolean juegoTerminado = false;

    public BattleshipP2P() {
        juego = new JuegoBattleship();
        red = new ConexionRed();
    }

    public void iniciar() {
        System.out.println("Selecciona un modo: 1.Consola | 2.Grafico");
        Scanner scanner = new Scanner(System.in);
        String modo = scanner.nextLine();
        if (modo.equals("1")) {
            vista = new InterfazConsola();
        } else {
            vista = new InterfazGrafica();
        }
        vista.VincularControlador(this);
        int eleccion = vista.pedirModoJuego();
        try {
            if (eleccion == 1) {
                vista.mostrarMensaje("Esperando rival");
                red.iniciarComoServidor();
                configurarJuego(true);
            } else {
                String ip = vista.pedirDireccionIP();
                red.iniciarComoCliente(ip);
                configurarJuego(false);
            }
        } catch (Exception e) {
            vista.mostrarMensaje("Error: " + e.getMessage());
        }

    }

    private void configurarJuego(boolean soyServidor) throws IOException {
  
        esMiTurno = soyServidor;
        juego.colocarBarcosAutomaticamente();
        vista.actualizarVistas(juego.getTableroPropio(), juego.getTableroEnemigo());
        vista.mostrarMensaje("Conectado " + (soyServidor ? "Tu turno" : "Esperando al rival"));
        if(soyServidor){
            red.enviar(ProtocoloBattleship.LISTO);
            red.recibir(); 
        } else {
            red.recibir(); 
            red.enviar(ProtocoloBattleship.LISTO);
        }
        if(!esMiTurno){
            esperarTurnoEnemigo();
        }
    }

    public void manejarDisparo(int f, int c) {
        if (juegoTerminado || !esMiTurno) return;

        if(juego.yaDisparado(f,c)){
            vista.mostrarMensaje("Ya has disparado ahí, elige otra coordenada");
            return;
        }

        ejecutarMiTurno(f, c);
    }

    
    private void ejecutarMiTurno(int f, int c) {

        try{
            red.enviar(ProtocoloBattleship.construirMensajeDisparo(f, c));
            vista.mostrarMensaje("Disparando  a (" + f + "," + c + ")");
            String respuesta = red.recibir();
            ProtocoloBattleship.Mensaje msg = ProtocoloBattleship.parsearMensaje(respuesta);
            procesarMensaje(msg);
            if(!esMiTurno && !juegoTerminado){
                esperarTurnoEnemigo();
            }
        } catch (IOException ex){
            ex.printStackTrace();

        }
    }


    private void esperarTurnoEnemigo() {
        vista.mostrarMensaje("Esperando al enemigo...");
        
        
        if (vista instanceof javax.swing.JFrame) {
            ((javax.swing.JFrame) vista).paint( ((javax.swing.JFrame) vista).getGraphics() );
        }

        try {
            boolean turnoEnemigo = true;
            while (turnoEnemigo && !juegoTerminado) {
                String mensaje = red.recibir(); 
                ProtocoloBattleship.Mensaje msg = ProtocoloBattleship.parsearMensaje(mensaje);
                procesarMensaje(msg);
                vista.actualizarVistas(juego.getTableroPropio(), juego.getTableroEnemigo());
                if (vista instanceof javax.swing.JFrame) {
                    ((javax.swing.JFrame) vista).paint( ((javax.swing.JFrame) vista).getGraphics() );
                }

                if (esMiTurno) {
                    turnoEnemigo = false;
                    vista.mostrarMensaje("tu turno");
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    
    }

    private void procesarMensaje(ProtocoloBattleship.Mensaje msg) throws IOException {
        if (msg.comando.equals(ProtocoloBattleship.DISPARAR)) {
            JuegoBattleship.ResultadoDisparo res = juego.recibirDisparo(msg.x, msg.y);
            String nombreBarco = juego.obtenerNombreBarcoEn(msg.x, msg.y);

            if (res == JuegoBattleship.ResultadoDisparo.AGUA) {
                red.enviar(ProtocoloBattleship.construirMensajeResultado(ProtocoloBattleship.FALLO, msg.x, msg.y, null));
                esMiTurno = true; 
            } else if (res == JuegoBattleship.ResultadoDisparo.IMPACTO) {
                red.enviar(ProtocoloBattleship.construirMensajeResultado(ProtocoloBattleship.IMPACTO, msg.x, msg.y, null));
                esMiTurno = false; 
            } else if (res == JuegoBattleship.ResultadoDisparo.HUNDIDO) {
                if (juego.todosHundidos()) {
                    red.enviar(ProtocoloBattleship.JUEGO_TERMINADO);
                    vista.mostrarMensaje("Perdiste");
                    juegoTerminado = true;
                } else {
                    red.enviar(ProtocoloBattleship.construirMensajeResultado(ProtocoloBattleship.HUNDIDO, msg.x, msg.y, nombreBarco));
                    esMiTurno = false; 
                }
            }
        } 
        else if (msg.comando.equals(ProtocoloBattleship.IMPACTO) || 
                 msg.comando.equals(ProtocoloBattleship.FALLO) || 
                 msg.comando.equals(ProtocoloBattleship.HUNDIDO)) {
            
          
            boolean acierto = !msg.comando.equals(ProtocoloBattleship.FALLO);
            juego.registrarEnEnemigo(msg.x, msg.y, acierto);
            
            esMiTurno = acierto; 
        } 
        else if (msg.comando.equals(ProtocoloBattleship.JUEGO_TERMINADO)) {
            vista.mostrarMensaje("Ganaste");

            juegoTerminado = true;
            esMiTurno = true; 
        }
        
        vista.actualizarVistas(juego.getTableroPropio(), juego.getTableroEnemigo());
    }

    public static void main(String[] args) {
        new BattleshipP2P().iniciar();
    }
}

package p12pruebas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class InterfazGrafica extends JFrame implements IVistaJuego {
    private GuiTablero tableroPropio;
    private GuiTablero tableroEnemigo;
    private JLabel etiquetaEstado;

    public InterfazGrafica() {
        super("Battleship-Gráfico");
        this.setSize(900, 550);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        etiquetaEstado = new JLabel("Bienvenido", SwingConstants.CENTER);
        etiquetaEstado.setFont(new Font("Segoe UI", Font.BOLD, 18));
        etiquetaEstado.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        this.add(etiquetaEstado, BorderLayout.NORTH);

        JPanel panelCentral = new JPanel(new GridLayout(1, 2, 20, 0)); 
        panelCentral.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel zonaPropia = new JPanel(new BorderLayout());
        zonaPropia.add(new JLabel("TU FLOTA", SwingConstants.CENTER), BorderLayout.NORTH);
        tableroPropio = new GuiTablero(false); 
        zonaPropia.add(tableroPropio, BorderLayout.CENTER);

        JPanel zonaEnemiga = new JPanel(new BorderLayout());
        zonaEnemiga.add(new JLabel("RADAR ENEMIGO", SwingConstants.CENTER), BorderLayout.NORTH);
        tableroEnemigo = new GuiTablero(true);
        zonaEnemiga.add(tableroEnemigo, BorderLayout.CENTER);
        panelCentral.add(zonaPropia);
        panelCentral.add(zonaEnemiga);
        this.add(panelCentral, BorderLayout.CENTER);
        this.setVisible(true);
    }

    
    public void actualizarVistas(char[][] matrizPropia, char[][] matrizEnemiga) {
        tableroPropio.actualizarDesdeMatriz(matrizPropia);
        tableroEnemigo.actualizarDesdeMatriz(matrizEnemiga);
    }

    public void setListenerDisparo(ActionListener listener) {
        tableroEnemigo.agregarListenerDisparo(listener);
    }

    public void mostrarMensaje(String msg) {
        etiquetaEstado.setText(msg);
    }

    @Override
    public int pedirModoJuego() {
        String[] opciones = {"Crear Partida (Servidor)", "Unirse (Cliente)"};
        int eleccion = JOptionPane.showOptionDialog(this, "¿Cómo deseas jugar?", "Battleship P2P",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
        return eleccion;
    }

    @Override
    public void VincularControlador(BattleshipP2P controlador) {
        this.setListenerDisparo(e -> {
            String comando = e.getActionCommand();
            String[] partes = comando.split(",");
            int f= Integer.parseInt(partes[0]);
            int c = Integer.parseInt(partes[1]);
            controlador.manejarDisparo(f, c);
        });
    }

    @Override
    public String pedirDireccionIP() {
        return JOptionPane.showInputDialog(this, "IP del Servidor:", "localhost");
    }

    @Override
    public void cerrar() {
        this.dispose();
    }

}

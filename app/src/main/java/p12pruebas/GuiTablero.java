package p12pruebas;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GuiTablero extends JPanel {
private JButton[][] celdas;
private boolean esEnemigo;

    public GuiTablero(boolean esEnemigo) {
        this.esEnemigo = esEnemigo;
        this.setLayout(new GridLayout(10, 10)); 
        this.celdas = new JButton[10][10];
        inicializarCeldas();
    }

    private void inicializarCeldas() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                JButton btn = new JButton();
                btn.setPreferredSize(new Dimension(40, 40)); 
                btn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                btn.setOpaque(true);
                btn.setBackground(new Color(173, 216, 230));
                btn.setActionCommand(i + "," + j);
                if (!esEnemigo) {
                    btn.setEnabled(false); 
                }

                celdas[i][j] = btn;
                this.add(btn);
            }
        }
    }

    public void actualizarDesdeMatriz(char[][] matrizLogica) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                char valor = matrizLogica[i][j];
                JButton btn = celdas[i][j];

                switch (valor) {
                    case '~': 
                        btn.setBackground(new Color(173, 216, 230));
                        break;
                    case 'X': 
                        btn.setBackground(Color.RED); 
                        btn.setText("X");
                        break;
                    case 'O': 
                        btn.setBackground(new Color(100, 149, 237)); 
                        break;
                    case '?': 
                        btn.setBackground(Color.LIGHT_GRAY);
                        break;
                    default: 
 
                        if (esEnemigo) {
                          
                            btn.setBackground(Color.LIGHT_GRAY); 
                        } else {
                            
                            btn.setBackground(Barco.getColorPorTipo(valor));
                            btn.setText(String.valueOf(valor)); 
                        }
                        break;
                }
            }
        }
    }

   
    public void agregarListenerDisparo(ActionListener listener) {
        if (!esEnemigo) return;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                celdas[i][j].addActionListener(listener);
            }
        }
    }
}

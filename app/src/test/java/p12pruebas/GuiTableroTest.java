package p12pruebas;

import org.junit.jupiter.api.Test;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JButton;
import static org.junit.jupiter.api.Assertions.*;
public class GuiTableroTest {
    @Test
    void testActualizarDesdeMatriz() {
        GuiTablero gui = new GuiTablero(false); 
        char[][] matrizMock = new char[10][10];
        for(int i=0; i<10; i++) for(int j=0; j<10; j++) matrizMock[i][j] = '~';
        matrizMock[0][0] = 'P'; 
        matrizMock[1][1] = 'X'; 
        gui.actualizarDesdeMatriz(matrizMock);
        Component[] comps = gui.getComponents();
        JButton btn00 = (JButton) comps[0]; 
        assertEquals(new Color(139, 69, 19), btn00.getBackground());
        JButton btn11 = (JButton) comps[11];
        assertEquals(Color.RED, btn11.getBackground());
    }
}

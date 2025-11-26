package p12pruebas;

import java.util.Arrays;
public class Tablero {
    private static final int TAMANIO = 10;
    private char[][] casillas;
    private char fondo;

    public Tablero(char fondo) {
        this.fondo = fondo;
        casillas = new char[TAMANIO][TAMANIO];
        for(char[] fila : casillas) {
            Arrays.fill(fila, fondo);
        }
    }

    public boolean esCoordenadaValida(int f, int c) {
        return f >= 0 && f < TAMANIO && c >= 0 && c < TAMANIO;
    }

    public char getCasilla(int f, int c) {
        return casillas[f][c];
    }
    public void marcarCasilla(int f, int c, char simbolo) {
        casillas[f][c] = simbolo;
    }
    public boolean puedeColocar(int f, int c, int tam, boolean horiz) {
        if (horiz) {
            if (c + tam > TAMANIO) return false;
            for (int i = 0; i < tam; i++) if (casillas[f][c+i] != fondo) return false;
        } else {
            if (f + tam > TAMANIO) return false;
            for (int i = 0; i < tam; i++) if (casillas[f+i][c] != fondo) return false;
        }
        return true;
    }
    public void colocarBarco(int f, int c, int tam, boolean horiz, char letra) {
        for (int i = 0; i < tam; i++) {
            if (horiz) casillas[f][c+i] = letra;
            else casillas[f+i][c] = letra;
        }

    }
    public char[][] getEstadoTablero() {
        return casillas;
    }

}

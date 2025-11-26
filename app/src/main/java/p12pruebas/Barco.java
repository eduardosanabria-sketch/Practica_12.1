package p12pruebas;
import java.awt.Color;

public class Barco  {
    private String nombre;
    private int longitud;
    private char simbolo;
    private int impactos;

    public Barco(String nombre, int longitud, char simbolo) {
        this.nombre = nombre;
        this.longitud = longitud;
        this.simbolo = simbolo;
        this.impactos = 0;
    }
    
     public static Color getColorPorTipo(char simbolo) {
        switch (simbolo) {
            case 'P': return new Color(139, 69, 19);  // Marrón
            case 'A': return new Color(169, 169, 169); // Gris oscuro
            case 'C': return new Color(119, 136, 153); // Gris azulado
            case 'S': return new Color(46, 139, 87);   // Verde mar
            case 'D': return new Color(218, 165, 32);  // Dorado
            default: return Color.GRAY;
        }
    }

   
    public void recibirImpacto() {
        if (impactos < longitud) {
            impactos++;
        }
    }

  
    public boolean estaHundido() {
        return impactos >= longitud;
    }

    public String getNombre() {
        return nombre;
    }

    public int getLongitud() {
        return longitud;
    }
    public char getSimbolo() {
        return simbolo;
    }



}

package p12pruebas;
import java.util.*;

public class JuegoBattleship {
    private Tablero tableroPropio;
    private Tablero tableroEnemigo;
    private List<Barco> barcos;
    private Set<String> posicionesDisparadas;

    public enum ResultadoDisparo {
        AGUA, IMPACTO, HUNDIDO, REPETIDO, ERROR
    }

    public JuegoBattleship() {
        tableroPropio = new Tablero('~');
        tableroEnemigo = new Tablero('?');
        posicionesDisparadas = new HashSet<>();
        barcos = new ArrayList<>();
        configurarBarcos();
    }



    private void configurarBarcos() {
        barcos.add(new Barco("PORTAAVIONES", 5, 'P'));
        barcos.add(new Barco("ACORAZADO", 4, 'A'));
        barcos.add(new Barco("CRUCERO", 3, 'C'));    
        barcos.add(new Barco("SUBMARINO", 3, 'S'));
        barcos.add(new Barco("DESTRUCTOR", 2, 'D'));
    }

    public void colocarBarcosAutomaticamente() {
        Random random = new Random();
        for(Barco barco : barcos){
            boolean colocado = false;
            while(!colocado){
                int f = random.nextInt(10);
                int c = random.nextInt(10);
                boolean horiz = random.nextBoolean();
                if (tableroPropio.puedeColocar(f, c, barco.getLongitud(), horiz)) {
                    tableroPropio.colocarBarco(f, c, barco.getLongitud(), horiz, barco.getSimbolo());
                    colocado = true;
                }
            }
        }
    }



    public ResultadoDisparo recibirDisparo(int f, int c) {
        if(!tableroPropio.esCoordenadaValida(f, c)) return ResultadoDisparo.ERROR;
        char estadoCasilla = tableroPropio.getCasilla(f, c);
        if(estadoCasilla == 'X' || estadoCasilla == 'O') return ResultadoDisparo.REPETIDO;
        if(estadoCasilla == '~'){
            tableroPropio.marcarCasilla(f, c, 'O');
            return ResultadoDisparo.AGUA;
        } else {
            tableroPropio.marcarCasilla(f, c, 'X');
            Barco barcoGolpeado = buscarBarcoPorSimbolo(estadoCasilla);
            if(barcoGolpeado != null){
                barcoGolpeado.recibirImpacto();
                if(barcoGolpeado.estaHundido()){
                    return ResultadoDisparo.HUNDIDO;
                }
            }
            return ResultadoDisparo.IMPACTO;
        }
    }

    public void registrarEnEnemigo(int f, int c, boolean impacto) {
        tableroEnemigo.marcarCasilla(f, c, impacto ? 'X' : 'O');
        posicionesDisparadas.add(f + "," + c);
    }

    public boolean yaDisparado(int f, int c) {
        return posicionesDisparadas.contains(f + "," + c);
    }

    public String obtenerNombreBarcoEn(int f, int c) {
       char cCelda = tableroPropio.getCasilla(f, c);
        Barco b = buscarBarcoPorSimbolo(cCelda);
        return (b != null) ? b.getNombre() : "BARCO";
    }

    private Barco buscarBarcoPorSimbolo(char letra) {
        for (Barco b : barcos) {
            if (b.getSimbolo() == letra) return b;
        }
        return null;
    }

    public boolean todosHundidos() {
       for (Barco b : barcos) {
            if (!b.estaHundido()) return false;
        }
        return true;
    }

    public char[][] getTableroPropio() { return tableroPropio.getEstadoTablero(); }
    public char[][] getTableroEnemigo() { return tableroEnemigo.getEstadoTablero(); }
}
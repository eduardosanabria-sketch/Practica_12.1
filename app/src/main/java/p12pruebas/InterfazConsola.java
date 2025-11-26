package p12pruebas;

import java.util.Scanner;

public class InterfazConsola  implements IVistaJuego {
    private Scanner scanner;
    private boolean activo=true;

    public InterfazConsola() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
    @Override
    public void actualizarVistas(char[][] propio, char[][] enemigo) {
        mostrarTableros(propio, enemigo);
    }

    @Override
    public int pedirModoJuego(){
        System.out.println("1. Servidor (Crear)| 2. Cliente (Unirse)");
        System.out.println("Elije una opción: ");
        int opcion = Integer.parseInt(scanner.nextLine());
        return (opcion ==1)? 1:2;
    }
    @Override
    public String pedirDireccionIP(){
        System.out.println("Ingresa la IP: ");
        return scanner.nextLine();
    }
    @Override
    public void cerrar(){
        activo=false;
        scanner.close();
    }

    @Override
    public void VincularControlador(BattleshipP2P controlador) {
        new Thread(() ->{
            while(activo){
                try{
                    int[] coords = pedirCoordenadas();
                    controlador.manejarDisparo(coords[0], coords[1]);
                } catch (Exception e){
                }
            }
        }).start();
    }

    public String pedirEntrada(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public int[] pedirCoordenadas() {
        while (true) {
            System.out.print("Ingresa coordenadas (fila,columna): ");
            String input = scanner.nextLine();
            try {
                String[] partes = input.split(",");
                return new int[]{Integer.parseInt(partes[0].trim()), Integer.parseInt(partes[1].trim())};
            } catch (Exception e) {
                System.out.println("Formato inválido.");
            }
        }
    }

    //
    public void mostrarTableros(char[][] propio, char[][] enemigo) {
        System.out.println("\n=== TU TABLERO ===       === ENEMIGO ===");
        System.out.println("  0 1 2 3 4 5 6 7 8 9      0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < 10; i++) {
            System.out.print(i + " ");
            for (char c : propio[i]) System.out.print(c + " ");
            System.out.print("   " + i + " ");
            for (char c : enemigo[i]) System.out.print(c + " ");
            System.out.println();
        }
    }
}

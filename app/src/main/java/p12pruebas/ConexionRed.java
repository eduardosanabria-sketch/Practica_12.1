package p12pruebas;

import java.io.*;
import java.net.*;

public class ConexionRed implements AutoCloseable {
    private Socket socket;
    private ServerSocket serverSocket;
    private PrintWriter out;
    private BufferedReader in;
    private final int PUERTO = 12345;

    public void iniciarComoServidor() throws IOException {
        serverSocket = new ServerSocket(PUERTO);
        socket = serverSocket.accept();
        configurarStreams();
    }

    public void iniciarComoCliente(String ip) throws IOException {
        socket = new Socket(ip, PUERTO);
        configurarStreams();
    }

    private void configurarStreams() throws IOException {
        out = new PrintWriter(socket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }

    public void enviar(String mensaje) {
        out.println(mensaje);
    }

    public String recibir() throws IOException {
        return in.readLine();
    }
    
    public String getIPRemota() {
        return socket.getInetAddress().toString();
    }

    @Override
    public void close() throws Exception {
        if (in != null) in.close();
        if (out != null) out.close();
        if (socket != null) socket.close();
        if (serverSocket != null) serverSocket.close();
    }
}

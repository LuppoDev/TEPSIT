package Java.SistemaDiPrenotazionePosti;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(6789)) {

            System.out.println("Server Indovina Numero avviato sulla porta 6789...");

            while (true) {
                try {
                    Socket clientSocket = serverSocket.accept();
                    System.out.println("[OK] Nuovo client connesso: " + clientSocket.getRemoteSocketAddress());

                    ThreadTCP clientThread = new ThreadTCP(clientSocket);
                    clientThread.start();

                } catch (IOException e) {
                    System.err.println("[ERROR] Errore nell'accettare la connessione: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.err.println("[ERROR] Errore nell'avvio del server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
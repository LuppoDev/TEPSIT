package Java.ServerContaVocaliConsonanti;

import java.io.*;
import java.net.*;

public class ServerT {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(6789)) {

            System.out.println("Server avviato - in attesa di connessioni sulla porta 6789...");
            System.out.println("Il server conta vocali e consonanti delle stringhe ricevute");
            System.out.println("Il client termina quando vocali == consonanti\n");

            while (true) {
                try {
                    Socket clientSocket = serverSocket.accept();
                    System.out.println("[OK] Nuovo client connesso: " + clientSocket.getRemoteSocketAddress());

                    ThreadTCP clientT = new ThreadTCP(clientSocket);
                    clientT.start();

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




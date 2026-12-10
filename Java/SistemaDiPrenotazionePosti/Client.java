package Java.SistemaDiPrenotazionePosti;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in);
             Socket socket = new Socket("localhost", 6789);
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter writer = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

            System.out.println("Client avviato - Connessione al server riuscita\n");

            // Legge il messaggio di benvenuto iniziale
            String benvenuto = reader.readLine();
            System.out.println("Server: " + benvenuto);

            while (true) {
                // Legge la richiesta di input o il messaggio dal server
                String serverMsg = reader.readLine();
                if (serverMsg == null || "FINE_PARTITA".equals(serverMsg)) {
                    break;
                }

                System.out.println("Server: " + serverMsg);

                // Se il server sta chiedendo un tentativo, legge da tastiera ed invia
                if (serverMsg.startsWith("TENTATIVO")) {
                    System.out.print("Tuo tentativo: ");
                    String m = scanner.nextLine();
                    writer.println(m);

                    // Legge la risposta al tentativo (Vinto, Perso, SUGGERIMENTO, NON_VALIDO)
                    String risposta = reader.readLine();
                    if (risposta == null) break;
                    System.out.println("Server: " + risposta);
                    System.out.println("---");
                }
            }

            System.out.println("Partita conclusa.");

        } catch (IOException e) {
            System.err.println("[ERROR] Errore durante la comunicazione: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
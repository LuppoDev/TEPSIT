package Java.ServerContaVocaliConsonanti;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClientThread {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in);
             Socket socket = new Socket("localhost", 6789);
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter writer = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

            System.out.println("Client avviato - connessione al server riuscita");
            System.out.println("Inserisci testo da inviare al server");
            System.out.println("Il client termina quando vocali == consonanti\n");

            while (true) {
                System.out.print("Inserisci testo: ");
                String message = scanner.nextLine();

                writer.println(message);
                System.out.println("[OK] Messaggio inviato al Server: " + message);
                System.out.println("[WAIT] In attesa di risposta dal server...");

                String serverResponse = reader.readLine();
                if (serverResponse == null) {
                    System.out.println("[WARN]  Il server ha chiuso la connessione.");
                    break;
                }
                System.out.println("Messaggio ricevuto dal Server: " + serverResponse);
                System.out.println("---");

                int[] counts = parseResponse(serverResponse);
                if (counts[0] == counts[1]) {
                    System.out.println("[SUCCESS] Vocali (" + counts[0] + ") == Consonanti (" + counts[1] + ") - Terminazione client");
                    break;
                }
            }

            System.out.println("Comunicazione completata con successo!");

        } catch (IOException e) {
            System.err.println("[ERROR] Errore durante la comunicazione: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static int[] parseResponse(String response) {
        int vocali = 0;
        int consonanti = 0;
        try {
            String[] parts = response.split(" ");
            for (String part : parts) {
                if (part.startsWith("VOCALI:")) {
                    vocali = Integer.parseInt(part.substring(7));
                } else if (part.startsWith("CONSONANTI:")) {
                    consonanti = Integer.parseInt(part.substring(11));
                }
            }
        } catch (Exception e) {
            System.err.println("Errore parsing risposta: " + response);
        }
        return new int[]{vocali, consonanti};
    }
}
package Java.ComunicazioneSocket;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClientServerReadLine extends Thread {

    private final Scope scope;

    ClientServerReadLine(Scope scope) {
        this.scope = scope;
    }

    @Override
    public void run() {
        switch (scope) {
            case CLIENT -> client();
            case SERVER -> server();
        }
    }

    private void client() {
        try (Socket socket = new Socket("localhost", 6789);
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter writer = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

            Scanner scr = new Scanner(System.in);

            while (true) {
                System.out.println("Scrivi l'operazione da eseguire (0 per uscire)");
                String messaggio = scr.nextLine().trim();

                writer.println(messaggio);

                String risposta = reader.readLine();
                if (risposta == null) {
                    System.out.println("Il server ha chiuso la connessione");
                    break;
                }
                System.out.println("📩 Risposta dal Server: " + risposta);

                if (messaggio.equals("0")) {
                    break;
                }
            }
            System.out.println("Client chiuso");
        } catch (IOException e) {
            System.err.println("Server non raggiungibile: " + e.getMessage());
        }
    }

    private void server() {
        try (ServerSocket serverSocket = new ServerSocket(6789)) {
            System.out.println("Server avviato...");

            try (Socket clientSocket = serverSocket.accept();
                 BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream(), StandardCharsets.UTF_8));
                 PrintWriter writer = new PrintWriter(new OutputStreamWriter(clientSocket.getOutputStream(), StandardCharsets.UTF_8), true)) {

                System.out.println("✅ Client connesso");

                String messaggio;
                while ((messaggio = reader.readLine()) != null) {
                    messaggio = messaggio.trim();

                    if (messaggio.equals("0")) {
                        writer.println("Connessione chiusa");
                        break;
                    }

                    int posOp = -1;
                    for (int i = 1; i < messaggio.length(); i++) {
                        char c = messaggio.charAt(i);
                        if (c == '+' || c == '-' || c == '*' || c == '/') {
                            posOp = i;
                            break;
                        }
                    }

                    String risposta;
                    if (posOp == -1) {
                        risposta = "ERRORE: operatore non trovato";
                    } else {
                        try {
                            double a = Double.parseDouble(messaggio.substring(0, posOp).trim());
                            char op = messaggio.charAt(posOp);
                            double b = Double.parseDouble(messaggio.substring(posOp + 1).trim());

                            switch (op) {
                                case '+' -> risposta = String.valueOf(a + b);
                                case '-' -> risposta = String.valueOf(a - b);
                                case '*' -> risposta = String.valueOf(a * b);
                                case '/' -> {
                                    if (b == 0) risposta = "ERRORE: divisione per zero";
                                    else risposta = String.valueOf(a / b);
                                }
                                default -> risposta = "ERRORE: operatore non valido";
                            }
                        } catch (NumberFormatException e) {
                            risposta = "ERRORE: numeri non validi";
                        }
                    }

                    writer.println(risposta);
                }
                System.out.println("Client disconnesso, server chiuso");
            }
        } catch (IOException e) {
            System.err.println("[ERROR] Errore: " + e.getMessage());
        }
    }
}
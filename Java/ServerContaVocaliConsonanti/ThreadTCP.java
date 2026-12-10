package Java.ServerContaVocaliConsonanti;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class ThreadTCP extends Thread {
    private final Socket clientSocket;

    public ThreadTCP(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        System.out.println("Thread avviato per client: " + clientSocket.getRemoteSocketAddress());

        try (Socket s = clientSocket;
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter writer = new PrintWriter(
                     new OutputStreamWriter(s.getOutputStream(), StandardCharsets.UTF_8), true)) {

            gestisciComunicazioneClient(reader, writer);

        } catch (IOException e) {
            System.err.println("[ERROR] Errore nella comunicazione con il client " +
                    clientSocket.getRemoteSocketAddress() + ": " + e.getMessage());
        } finally {
            System.out.println("Thread terminato per client: " + clientSocket.getRemoteSocketAddress());
        }
    }

    private void gestisciComunicazioneClient(BufferedReader reader, PrintWriter writer)
            throws IOException {

        String clientMessage;
        while ((clientMessage = reader.readLine()) != null) {

            System.out.println("Messaggio da " + clientSocket.getRemoteSocketAddress() + ": " + clientMessage);

            int[] counts = contaVocaliConsonanti(clientMessage);
            int vocali = counts[0];
            int consonanti = counts[1];

            String response = "VOCALI:" + vocali + " CONSONANTI:" + consonanti;
            writer.println(response);
            System.out.println("[OK] Risposta inviata a " + clientSocket.getInetAddress() + ": " + response);
        }
    }

    private int[] contaVocaliConsonanti(String s) {
        int vocali = 0;
        int consonanti = 0;
        String lower = s.toLowerCase();
        for (char c : lower.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                if ("aeiou".indexOf(c) >= 0) {
                    vocali++;
                } else {
                    consonanti++;
                }
            }
        }
        return new int[]{vocali, consonanti};
    }
}
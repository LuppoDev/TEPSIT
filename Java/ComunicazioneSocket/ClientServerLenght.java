package Java.ComunicazioneSocket;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClientServerLenght extends Thread {

    private final Scope scope;

    ClientServerLenght(Scope scope) {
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
            System.out.println("Server (Metodo 3) avviato...");
            while (true) {
                try (Socket clientSocket = serverSocket.accept();
                     DataInputStream dataIn = new DataInputStream(new BufferedInputStream(clientSocket.getInputStream()));
                     DataOutputStream dataOut = new DataOutputStream(new BufferedOutputStream(clientSocket.getOutputStream()))) {

                    System.out.println("✅ Client connesso");

                    // 1. Leggi la lunghezza del messaggio (4 byte)
                    // ricevuta dal CLIENT
                    int lunghezza = dataIn.readInt();

                    // 2. Prepara un array di byte grande quanto la lunghezza
                    byte[] buffer = new byte[lunghezza];

                    // 3. Leggi ESATTAMENTE tutti i byte (blocca finché non li ha tutti)
                    dataIn.readFully(buffer);

                    // 4. Converti in stringa
                    String messaggio = new String(buffer, "UTF-8");
                    System.out.println("Ricevuto: " + messaggio);
                    // 5. Prepara e invia la risposta al CLIENT
                    String risposta = messaggio.toUpperCase();
                    byte[] rispostaBytes = risposta.getBytes("UTF-8");

                    // 6. Invia prima la lunghezza della risposta, poi i byte
                    dataOut.writeInt(rispostaBytes.length);
                    dataOut.write(rispostaBytes);
                    dataOut.flush();
                } catch (IOException e) {
                    System.err.println("[ERROR] Errore: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
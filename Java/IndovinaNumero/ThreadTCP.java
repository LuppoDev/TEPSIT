package Java.IndovinaNumero;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class ThreadTCP extends Thread {
    private final Socket clientSocket;
    private static final int MAX_TENTATIVI = 3;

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

            gioca(reader, writer);

        } catch (IOException e) {
            System.err.println("[ERROR] Errore nella comunicazione con il client " +
                    clientSocket.getRemoteSocketAddress() + ": " + e.getMessage());
        } finally {
            System.out.println("Thread terminato per client: " + clientSocket.getRemoteSocketAddress());
        }
    }

    private void gioca(BufferedReader reader, PrintWriter writer) throws IOException {
        Random random = new Random();
        int numeroSegreto = random.nextInt(10) + 1; // Genera numero tra 1 e 10
        int tentativiRimasti = MAX_TENTATIVI;
        boolean indovinato = false;

        System.out.println("Client " + clientSocket.getRemoteSocketAddress() + " - Numero segreto generato: " + numeroSegreto);

        writer.println("BENVENUTO! Ho generato un numero tra 1 e 10. Hai " + MAX_TENTATIVI + " tentativi.");

        while (tentativiRimasti > 0 && !indovinato) {
            writer.println("TENTATIVO (" + (MAX_TENTATIVI - tentativiRimasti + 1) + "/" + MAX_TENTATIVI + ") - Inserisci un numero tra 1 e 10:");

            String line = reader.readLine();
            if (line == null) {
                System.out.println("Client " + clientSocket.getRemoteSocketAddress() + " disconnesso.");
                return;
            }

            int numeroInserito;
            try {
                numeroInserito = Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                writer.println("NON_VALIDO: Devi inserire un numero intero!");
                continue; // Non consuma un tentativo in caso di input non valido
            }

            System.out.println("Client " + clientSocket.getRemoteSocketAddress() + " ha giocato: " + numeroInserito);

            if (numeroInserito < 1 || numeroInserito > 10) {
                writer.println("NON_VALIDO: Il numero deve essere compreso tra 1 e 10!");
                continue;
            }

            tentativiRimasti--;

            if (numeroInserito == numeroSegreto) {
                indovinato = true;
                writer.println("Vinto! Hai indovinato il numero " + numeroSegreto + "!");
                System.out.println("Client " + clientSocket.getRemoteSocketAddress() + " ha VINTO!");
            } else if (tentativiRimasti == 0) {
                writer.println("Perso! Tentativi esauriti. Il numero segreto era " + numeroSegreto + ".");
                System.out.println("Client " + clientSocket.getRemoteSocketAddress() + " ha PERSO.");
            } else if (numeroInserito < numeroSegreto) {
                writer.println("SUGGERIMENTO: Il numero segreto e' MAGGIORE di " + numeroInserito);
            } else {
                writer.println("SUGGERIMENTO: Il numero segreto e' MINORE di " + numeroInserito);
            }
        }

        writer.println("FINE_PARTITA");
    }
}
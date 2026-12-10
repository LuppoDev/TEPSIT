package Java.ComunicazioneSocket;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class ClientServerByte extends Thread {

    private final Scope scope;

    ClientServerByte(Scope scope) {
        this.scope = scope;
    }

    @Override
    public void run() {
        switch (scope) {
            case CLIENT -> client();
            case SERVER -> server();
            default -> throw new IllegalArgumentException("Scope non valido");
        }
    }

    private void client() {
        try(Socket socket = new Socket ("localhost", 6789);
            BufferedOutputStream outputStream = new BufferedOutputStream(socket.getOutputStream());
            BufferedInputStream inputStream = new BufferedInputStream(socket.getInputStream())){

            System.out.println("Connesso al server - pronto per la comunicazione!");

            String message = "Ciao Server!";

            byte[] messageBytes = message.getBytes(StandardCharsets.UTF_8);

            outputStream.write(messageBytes);

            outputStream.flush();

            System.out.println("Messaggio inviato al Server: " + message);

            System.out.println("In attesa di risposta dal server...");

            ByteArrayOutputStream responseBuffer = new ByteArrayOutputStream();
            byte[] tempBuffer = new byte[1024];
            int bytesLetti;

            while ((bytesLetti = inputStream.read(tempBuffer)) != -1){
                responseBuffer.write(tempBuffer, 0, bytesLetti);

                if(inputStream.available() == 0){
                    break;
                }
            }

            String serverResponse = responseBuffer.toString(StandardCharsets.UTF_8);
            System.out.println("Messaggio ricevuto dal server: " + serverResponse);

            System.out.println("Comunicazione completata con successo");

        }catch(IOException e){
            System.err.println("Errore: " + e);
        }
    }

    private void server() {
        try (ServerSocket serverSocket = new ServerSocket(6789)) {
            System.out.println("Server in ascolto...");
            try (Socket clientSocket = serverSocket.accept();
                 BufferedInputStream inputStream = new BufferedInputStream(clientSocket.getInputStream());
                 BufferedOutputStream outputStream = new BufferedOutputStream(clientSocket.getOutputStream());
                 ) {
                System.out.println("Client connesso");

                ByteArrayOutputStream requestBuffer = new ByteArrayOutputStream();
                byte[] temp = new byte[1024];
                int i;

                while ((i = inputStream.read(temp)) != -1) {
                    requestBuffer.write(temp, 0, i);

                    if (inputStream.available() == 0) {
                        break;
                    }
                }

                String clientMessage = requestBuffer.toString(StandardCharsets.UTF_8);

                System.out.println("Messaggio ricevuto: " + clientMessage);

                String response = "Messaggio ricevuto";

                byte[] responseBytes = response.getBytes(StandardCharsets.UTF_8);
                outputStream.write(responseBytes);

                outputStream.flush();

                System.out.println("Messaggio inviato");
                System.out.println("Comunicazione terminata");
            } catch (IOException e) {
                System.err.println("Errore: " + e);
            }
        } catch (IOException e) {
            System.err.println("Errore: " + e);
        }
    }
}

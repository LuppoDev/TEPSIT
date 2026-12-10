package Java.ServerClientUDPCountdown;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Server {
    public static void main(String[] args) {
        try (DatagramSocket serverSocket = new DatagramSocket(6789)) {
            byte[] bufferIN = new byte[1401];

            System.out.println("Server UDP avviato sulla porta 6789...");

            while (true) {
                DatagramPacket receivePacket = new DatagramPacket(bufferIN, bufferIN.length);
                serverSocket.receive(receivePacket);

                InetAddress clientAddress = receivePacket.getAddress();
                int clientPort = receivePacket.getPort();

                // --- CONTROLLO DI TRONCAMENTO IN RICEZIONE 1401---
                if (receivePacket.getLength() == bufferIN.length) {
                    String err = "ERR messaggio troppo lungo";
                    byte[] errBytes = err.getBytes("UTF-8");
                    serverSocket.send(new DatagramPacket(
                            errBytes, errBytes.length, clientAddress, clientPort));
                    continue;
                }
                // ---------------------------------------------

                //superato controllo di troncamento
                String received = new String(receivePacket.getData(), 0,
                        receivePacket.getLength(), "UTF-8");
                System.out.println("RICEVUTO: " + received);

                // Terminazione server
                if (received.equalsIgnoreCase("fine")) {
                    System.out.println("Server in chiusura...");
                    break;
                }

                // Elaborazione risposta
                int response = Integer.parseInt(received);
                if (response < 0) {
                    inviaRisposta(serverSocket, clientAddress, clientPort, "ERRORE: numero negativo");
                } else {
                    for (int i = response; i >= 0; i--) {
                        inviaRisposta(serverSocket, clientAddress, clientPort, String.valueOf(i));
                        Thread.sleep(100);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Errore server: " + e.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private static void inviaRisposta(DatagramSocket serverSocket, InetAddress clientAddress, int clientPort, String risposta) throws IOException {
        byte[] buffer = risposta.getBytes("UTF-8");
        // --- CONTROLLO PRIMA DELL'INVIO evita frammentazione DELLA RISPOSTA ---
        if (buffer.length > 1400) {
            String err = "ERR risposta troppo lunga";
            byte[] errBytes = err.getBytes("UTF-8");
            serverSocket.send(new DatagramPacket(
                    errBytes, errBytes.length, clientAddress, clientPort));
            return;
        }
        // ----------Superato controllo----------------------
        DatagramPacket sendPacket = new DatagramPacket(
                buffer, buffer.length, clientAddress, clientPort);
        serverSocket.send(sendPacket);
    }
}
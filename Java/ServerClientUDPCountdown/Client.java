package Java.ServerClientUDPCountdown;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            InetAddress serverAddress = InetAddress.getByName("localhost");
            int serverPort = 6789;

            try (DatagramSocket clientSocket = new DatagramSocket();
                 Scanner scanner = new Scanner(System.in)) {

                while (true) {
                    System.out.print("Inserisci numero da inviare: ");
                    String message = scanner.nextLine();

                    // --- CONTROLLO PRIMA DELL'INVIO evita frammentazione ---
                    byte[] bufferOUT = message.getBytes("UTF-8");
                    if (bufferOUT.length > 1400) {
                        System.out.println("ERR messaggio troppo lungo");
                        continue;
                    }
                    // --------------------------------------------------------

                    // Invio messaggio
                    DatagramPacket sendPacket = new DatagramPacket(bufferOUT, bufferOUT.length, serverAddress, serverPort);
                    clientSocket.send(sendPacket);

                    // Ricezione countdown (inner loop)
                    while (true) {
                        byte[] bufferIN = new byte[1401];
                        DatagramPacket receivePacket = new DatagramPacket(bufferIN, bufferIN.length);
                        clientSocket.receive(receivePacket);

                        // --- CONTROLLO DI TRONCAMENTO IN RICEZIONE 1401---
                        if (receivePacket.getLength() == bufferIN.length) {
                            System.out.println("ERR messaggio troppo lungo (troncato)");
                            continue;
                        }
                        // ---------------------------------------------

                        String response = new String(receivePacket.getData(), 0,
                                receivePacket.getLength(), "UTF-8");
                        System.out.println("Risposta dal server: " + response);

                        if (response.startsWith("ERR")) {
                            break;
                        }

                        try {
                            if (Integer.parseInt(response) == 0) {
                                return;
                            }
                        } catch (NumberFormatException e) {
                            // Non un numero, continua ad ascoltare
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Errore client: " + e.getMessage());
        }
    }
}
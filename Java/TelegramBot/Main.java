package Java.TelegramBot;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;

public class Main {
    private static final String TOKEN = "9191388921:AAGljCW4nBvHXgQil9exmkZdGPBaTDXjT48";

    private static final String CHAT_ID = "795102378";

    public static void main(String[] args) {
        String message = "Ciao, come va?";
        // Il messaggio da inviare
        sendMessage(message);
    }

    public static void sendMessage(String message) {
        try {
            String url = "https://api.telegram.org/bot" + TOKEN +
                    "/sendMessage";
            String jsonInputString = "{\"chat_id\": \"" + CHAT_ID + "\",\"text\": \"" + message + "\"}";
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .POST(BodyPublishers.ofString(jsonInputString))
                    //scrive una stringa nel body
                    .build();
            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());
            //Utilizzo il codice di risposta per stampare un riscontro
            System.out.println("Response Code: " +
                    response.statusCode());
            if (response.statusCode() == 200) {
                System.out.println("Messaggio inviato con successo!");
            } else {
                System.out.println("Errore nell'invio del messaggio: " +
                        response.body());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
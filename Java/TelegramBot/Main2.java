import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

/**
 * Telegram Bot template using long polling.
 * Requires org.json library (not included in JDK).
 * Add as dependency: Maven: org.json:json:20231013
 * Or download json.jar and add to classpath.
 */
public class Main2 {
    public static void main(String[] args) {
        String token = "TUO_BOT_TOKEN";

        HttpClient client = HttpClient.newHttpClient();
        long offset = 0;

        System.out.println("Bot avviato. In ascolto per /go...");
        System.out.println("NOTA: Richiede libreria org.json (non inclusa nel JDK)");
        System.out.println("Aggiungi: Maven org.json:json:20231013 o json.jar al classpath");

        while (true) {
            try {
                // 1. Long polling per ottenere i nuovi messaggi da Telegram
                String urlUpdates = "https://api.telegram.org/bot" + token + "/getUpdates?offset=" + offset + "&timeout=10";
                HttpRequest reqUpdates = HttpRequest.newBuilder(URI.create(urlUpdates)).build();
                HttpResponse<String> resUpdates = client.send(reqUpdates, HttpResponse.BodyHandlers.ofString());

                // NOTE: Per parseare la risposta JSON serve la libreria org.json
                // Esempio con org.json:
                // JSONObject jsonTelegram = new JSONObject(resUpdates.body());
                // if (jsonTelegram.optBoolean("ok", false)) { ... }

                System.out.println("Risposta grezza: " + resUpdates.body());

            } catch (Exception e) {
                System.out.println("Errore: " + e.getMessage() + ". Attendo 3 secondi...");
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException ignored) {}
            }
        }
    }
}
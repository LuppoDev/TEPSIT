package Java.PotterAPI;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {

    static final String BASE = "https://potterapi-fedeperin.vercel.app";

    public static void main(String[] args) throws Exception {

        // 1. Titolo del secondo libro in spagnolo (2° "title" della lista)
        String libriEs = chiama("/es/books");
        System.out.println("Titolo 2° libro (ES): " + leggiCampo(libriEs, "title", 2));

        // 2. Pagine del sesto libro (6° "pages" della lista)
        String libriEn = chiama("/en/books");
        System.out.println("Pagine 6° libro: " + leggiCampo(libriEn, "pages", 6));

        // 3. Casa di Luna Lovegood in francese
        String luna = chiama("/fr/characters?search=Luna%20Lovegood");
        System.out.println("Casa di Luna Lovegood: " + leggiCampo(luna, "hogwartsHouse", 1));

        // 4. Data di nascita di Remus Lupin
        String remus = chiama("/en/characters?search=Remus%20Lupin");
        System.out.println("Nascita di Remus Lupin: " + leggiCampo(remus, "birthdate", 1));
    }

    // Fa la richiesta GET e restituisce il testo della risposta
    static String chiama(String percorso) throws Exception {
        HttpRequest richiesta = HttpRequest.newBuilder()
                .uri(URI.create(BASE + percorso))
                .GET()
                .build();
        HttpResponse<String> risposta = HttpClient.newHttpClient()
                .send(richiesta, HttpResponse.BodyHandlers.ofString());
        return risposta.body();
    }

    // Restituisce il valore dell'n-esimo campo con quel nome
    static String leggiCampo(String json, String campo, int n) {
        // sostituisco le parentesi con virgole, poi spezzo ad ogni virgola
        String pulito = json.replace("{", ",").replace("}", ",")
                .replace("[", ",").replace("]", ",");
        String[] pezzi = pulito.split(",");

        int trovati = 0;
        for (int i = 0; i < pezzi.length; i++) {
            String pezzo = pezzi[i].trim();

            if (pezzo.startsWith("\"" + campo + "\":")) {
                trovati++;
                if (trovati == n) {
                    String valore = pezzo.substring(pezzo.indexOf(":") + 1).trim();

                    // se il testo contiene virgole (es. "December 10, 1960")
                    // riattacco i pezzi finché non trovo la virgoletta di chiusura
                    if (valore.startsWith("\"")) {
                        while ((!valore.endsWith("\"") || valore.length() == 1) && i + 1 < pezzi.length) {
                            i++;
                            valore = valore + "," + pezzi[i];
                        }
                    }
                    return valore.replace("\"", "");
                }
            }
        }
        return "non trovato";
    }
}
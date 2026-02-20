package service;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiService {

    private static finalString apiKey = System.getenv("EXCHANGE_API_KEY");
    String url = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/USD";

    public double buscarTaxa(String base, String destino) throws Exception {

        String url = API_BASE + "/latest/" + base;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());

        JsonObject jsonObject = JsonParser.parseString(response.body()).getAsJsonObject();
        JsonObject rates = jsonObject.getAsJsonObject("conversion_rates");

        return rates.get(destino).getAsDouble();
    }
}
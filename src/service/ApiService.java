package service;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiService {

    private static final String API_KEY = System.getenv("API_KEY");

    public double getExchangeRate(String from, String to) {

        if (API_KEY == null) {
            throw new RuntimeException(
                    "API_KEY não configurada. Defina como variável de ambiente.");
        }

        String url = "https://v6.exchangerate-api.com/v6/"
                + API_KEY + "/latest/" + from;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Erro HTTP: " + response.statusCode());
            }

            JsonObject jsonObject =
                    JsonParser.parseString(response.body()).getAsJsonObject();

            if (!jsonObject.get("result").getAsString().equals("success")) {
                throw new RuntimeException("Erro retornado pela API.");
            }

            JsonObject rates =
                    jsonObject.getAsJsonObject("conversion_rates");

            if (!rates.has(to)) {
                throw new RuntimeException("Moeda inválida: " + to);
            }

            return rates.get(to).getAsDouble();

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(
                    "Erro ao conectar com a API: " + e.getMessage());
        }
    }
}}
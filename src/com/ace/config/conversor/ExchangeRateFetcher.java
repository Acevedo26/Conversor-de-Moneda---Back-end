package com.ace.config.conversor;

import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class ExchangeRateFetcher extends RateFetcher{
    private static final String apiKey ="5c9716ddd73f384d08b9905b";
    private  static  final String baseURL = "https://v6.exchangerate-api.com/v6/"+ apiKey +"/latest/USD";

    @Override
    public Map<String, Double> fetchRates(String conversionRates) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseURL + conversionRates.toUpperCase()))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new RuntimeException("Error API: " + response.statusCode() + " - Verifica tu clave");
        }
        Gson gson = new Gson();
        ExchangeRateResponse data = gson.fromJson(response.body(), ExchangeRateResponse.class);

        if (!"success".equals(data.result())) {
            throw new RuntimeException("API no exitosa: " + data.result());
        }

        return data.conversionRates();
    }
}

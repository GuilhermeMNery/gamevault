package com.gamevault.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;

@Service
public class RequestApi {
    private final HttpClient client = HttpClient.newHttpClient();
    @Value("${rawg.api.key}") private String rawgApiKey;
    private String url = "https://api.rawg.io/api/games?key=";
    public String requestData(String game) throws IOException, InterruptedException {
        url = url  + rawgApiKey + "&search=" + game;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
        if (response.statusCode() == 200) {
            return response.body();
        }
        return "";
    }
}
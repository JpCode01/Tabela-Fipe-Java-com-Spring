package br.com.alura.fipe.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoApi  {
    public String obterDados(String endereco) {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(endereco))
//                .header("accept", "application/json")
//                .header("X-Subscription-Token", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VySWQiOiJiYmM5YzcyZi0zZmJlLTRjNzAtYTUxMi1mMGU4YWI5MjU3YzQiLCJlbWFpbCI6ImpvYW9wdmdhcmJpbkBnbWFpbC5jb20iLCJpYXQiOjE3NTU3OTY3ODl9.XHvX-b71bZ1d76gcpjyeq2WxMVIgRYjJiuSoCxBODiY")
                .build();
        HttpResponse<String> response = null;
        try {
            response = client
                    .send(httpRequest, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
        String json = response.body();
        return json;

    }
}

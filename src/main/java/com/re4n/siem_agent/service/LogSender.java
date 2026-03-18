package com.re4n.siem_agent.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.re4n.siem_agent.model.LogEventDTO;

import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class LogSender {
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public void send(LogEventDTO logEvent){
        try{
            String jsonBody = mapper.writeValueAsString(logEvent);

            String URL_RECEPTOR = "http://localhost:8080/api/v1/ingest";
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL_RECEPTOR))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 202){
                System.out.println("[AGENT] SENT SUCCESSFULLY!");
            } else {System.out.println("[AGENT] ERROR: " + response.statusCode());}
        } catch (Exception e) {
            System.err.println("[AGENT] CRITICAL FAILURE: " + e.getMessage());
        }
    }
}

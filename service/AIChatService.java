package com.samvidhan.connect.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.springframework.stereotype.Service;

@Service
public class AIChatService {

    public String askQuestion(String userMessage) {

        try {

            String requestBody = """
            {
              "model": "llama3",
              "prompt": "%s",
              "stream": false
            }
            """.formatted(userMessage.replace("\"", "\\\""));

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:11434/api/generate"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            String body = response.body();

            int start = body.indexOf("\"response\":\"") + 12;
            int end = body.indexOf("\",\"done\"");

            if (start > 0 && end > start) {
                return body.substring(start, end)
                        .replace("\\n", "\n")
                        .replace("\\\"", "\"");
            }

            return "AI response parsing failed";

        } catch (Exception e) {
            return "AI service error: " + e.getMessage();
        }
    }
}
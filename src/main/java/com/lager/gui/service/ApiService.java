package com.lager.gui.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lager.gui.model.Kategorie;
import com.lager.gui.model.Lieferant;
import com.lager.gui.model.Produkt;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ApiService {

    private static final String BASE_URL = "http://localhost:8080/api";
    private HttpClient client = HttpClient.newHttpClient();
    private Gson gson = new Gson();

    // ═══ PRODUKTE ═══

    public List<Produkt> alleProdukte() {
        String json = get("/produkte");
        Type type = new TypeToken<List<Produkt>>(){}.getType();
        return gson.fromJson(json, type);
    }

    public Produkt produktErstellen(Produkt p) {
        String json = post("/produkte", gson.toJson(p));
        return gson.fromJson(json, Produkt.class);
    }

    public Produkt produktAktualisieren(Long id, Produkt p) {
        String json = put("/produkte/" + id, gson.toJson(p));
        return gson.fromJson(json, Produkt.class);
    }

    public void produktLoeschen(Long id) {
        delete("/produkte/" + id);
    }

    // ═══ KATEGORIEN ═══

    public List<Kategorie> alleKategorien() {
        String json = get("/kategorien");
        Type type = new TypeToken<List<Kategorie>>(){}.getType();
        return gson.fromJson(json, type);
    }

    public Kategorie kategorieErstellen(Kategorie k) {
        String json = post("/kategorien", gson.toJson(k));
        return gson.fromJson(json, Kategorie.class);
    }

    public void kategorieLoeschen(Long id) {
        delete("/kategorien/" + id);
    }
    
    public Kategorie kategorieAktualisieren(Long id, Kategorie k) {
        String json = put("/kategorien/" + id, gson.toJson(k));
        return gson.fromJson(json, Kategorie.class);
    }

    public Lieferant lieferantAktualisieren(Long id, Lieferant l) {
        String json = put("/lieferanten/" + id, gson.toJson(l));
        return gson.fromJson(json, Lieferant.class);
    }

    // ═══ LIEFERANTEN ═══

    public List<Lieferant> alleLieferanten() {
        String json = get("/lieferanten");
        Type type = new TypeToken<List<Lieferant>>(){}.getType();
        return gson.fromJson(json, type);
    }

    public Lieferant lieferantErstellen(Lieferant l) {
        String json = post("/lieferanten", gson.toJson(l));
        return gson.fromJson(json, Lieferant.class);
    }

    public void lieferantLoeschen(Long id) {
        delete("/lieferanten/" + id);
    }

    // ═══ HTTP Hilfsmethoden ═══

    private String get(String endpoint) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .GET()
                .build();
            HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (IOException | InterruptedException e) {
            System.out.println("GET Fehler: " + e.getMessage());
            return "[]";
        }
    }

    private String post(String endpoint, String body) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
            HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (IOException | InterruptedException e) {
            System.out.println("POST Fehler: " + e.getMessage());
            return "{}";
        }
    }

    private String put(String endpoint, String body) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(body))
                .build();
            HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (IOException | InterruptedException e) {
            System.out.println("PUT Fehler: " + e.getMessage());
            return "{}";
        }
    }

    private String delete(String endpoint) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .DELETE()
                .build();
            HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (IOException | InterruptedException e) {
            System.out.println("DELETE Fehler: " + e.getMessage());
            return "";
        }
    }
    
    
}
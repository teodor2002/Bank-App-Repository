package com.igs.rest.provider;

import com.igs.rest.model.AccountDTO;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.UUID;

public class AccountREST {
    protected final String baseUrl;
    protected final HttpClient client;
    protected final ObjectMapper mapper;

    // Constructor
    public AccountREST(String baseUrl) {
        this.baseUrl = baseUrl;
        this.client = HttpClient.newHttpClient();
        this.mapper = new ObjectMapper();
    }

    // REST Getters
    public AccountDTO getAccountByID(UUID accountID) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/accounts/" + accountID))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 404) {
                return null;
            }

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Failed to fetch account. Status: " + response.statusCode()
                                + "\nBody: " + response.body()
                );
            }

            return mapper.readValue(response.body(), AccountDTO.class);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public List<AccountDTO> getAccountsByUserID(UUID userID) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/accounts?userID=" + userID))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 404) {
                return List.of();
            }

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Failed to fetch user accounts. Status: " + response.statusCode()
                                + "\nBody: " + response.body()
                );
            }

            return mapper.readValue(
                    response.body(),
                    new TypeReference<List<AccountDTO>>() {}
            );

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public List<AccountDTO> getAllAccounts() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/accounts"))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 404) {
                return null;
            }

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Failed to fetch accounts. Status: " + response.statusCode()
                                + "\nBody: " + response.body()
                );
            }

            return mapper.readValue(
                    response.body(),
                    new TypeReference<List<AccountDTO>>() {});

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    // REST Updaters
    /* /accounts */
    public AccountDTO createAccount(AccountDTO account) {
        try {
            String json = mapper.writeValueAsString(account);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/accounts"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 201 &&
                    response.statusCode() != 200) {
                throw new RuntimeException(
                        "Failed to create account. Status: " + response.statusCode()
                                + "\nBody: " + response.body()
                );
            }

            return mapper.readValue(
                    response.body(),
                    AccountDTO.class
            );

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /* /accounts/{id} */
    public AccountDTO updateAccount(AccountDTO account) {
        try {
            String json = mapper.writeValueAsString(account);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/accounts/" + account.getAccountID()))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Failed to update account. Status: " + response.statusCode()
                                + "\nBody: " + response.body()
                );
            }

            return mapper.readValue(
                    response.body(),
                    AccountDTO.class
            );

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /* /accounts/{id} */
    public void deleteAccount(UUID accountID) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/accounts/" + accountID))
                    .DELETE()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200 &&
                    response.statusCode() != 204) {
                throw new RuntimeException(
                        "Failed to delete account. Status: " + response.statusCode()
                                + "\nBody: " + response.body()
                );
            }

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

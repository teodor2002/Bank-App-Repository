package com.igs.rest.provider;

import com.igs.rest.model.UserDTO;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.UUID;

public class UserREST {
    private final String baseUrl;
    private final HttpClient client;
    private final ObjectMapper mapper;

    // Constructor
    public UserREST(String baseUrl) {
        this.baseUrl = baseUrl;
        this.client = HttpClient.newHttpClient();
        this.mapper = new ObjectMapper();
    }

    // REST Getters
    /* /users/{id} */
    public UserDTO getUser(UUID id) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/users/" + id))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 404) {
                return null;
            }

            if (response.statusCode() != 200) {
                throw new RuntimeException("Failed to fetch user. Status: " + response.statusCode()
                        + "\nBody: " + response.body()
                );
            }

            return mapper.readValue(
                    response.body(),
                    UserDTO.class
            );
        }
        catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /* /users?cnp= */
    public UserDTO getUserByCnp(String cnp) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/users?cnp=" + cnp))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 404) {
                return null;
            }

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Failed to fetch user by CNP. Status: " + response.statusCode()
                                + "\nBody: " + response.body()
                );
            }

            return mapper.readValue(
                    response.body(),
                    UserDTO.class
            );
        }
        catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /* /users */
    public List<UserDTO> getUsers(){
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/users"))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 404) {
                return null;
            }

            if (response.statusCode() != 200) {
                throw new RuntimeException("Failed to fetch users. Status: " + response.statusCode());
            }

            return mapper.readValue(
                    response.body(),
                    new TypeReference<List<UserDTO>>() {}
            );
        }
        catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    // REST Updaters
    /* /users */
    public UserDTO createUser(UserDTO user) {
        try {
            String json = mapper.writeValueAsString(user);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/users"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 201 && response.statusCode() != 200) {
                throw new RuntimeException(
                        "Failed to create user. Status: " + response.statusCode()
                                + "\nBody: " + response.body()
                );
            }

            return mapper.readValue(response.body(), UserDTO.class);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /* /users/{id} */
    public UserDTO updateUser(UserDTO user) {
        try {
            String json = mapper.writeValueAsString(user);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/users/" + user.getUserID()))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Failed to update user. Status: " + response.statusCode()
                                + "\nBody: " + response.body()
                );
            }

            return mapper.readValue(response.body(), UserDTO.class);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /* /users/{id} */
    public void deleteUser(UUID userID) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/users/" + userID))
                    .DELETE()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200 &&
                    response.statusCode() != 204) {
                throw new RuntimeException(
                        "Failed to delete user. Status: " + response.statusCode()
                                + "\nBody: " + response.body()
                );
            }

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

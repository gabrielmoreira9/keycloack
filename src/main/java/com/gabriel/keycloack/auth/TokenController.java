package com.gabriel.keycloack.auth;

import org.springframework.http.MediaType;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RequestMapping("/token")
@RestController

public class TokenController {

    private final RestClient restClient = RestClient.create();

    @PostMapping("/")
    public String token(@RequestBody User user) {

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("client_id", user.clienteId);
        formData.add("grant_type", user.grantType);
        formData.add("username", user.user);
        formData.add("password", user.password);

        return restClient.post()
                .uri("http://localhost:8080/realms/lab/protocol/openid-connect/token")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(formData)
                .retrieve()
                .body(String.class);
    }

    public record User(String password, String clienteId, String grantType, String user) {
    }
}

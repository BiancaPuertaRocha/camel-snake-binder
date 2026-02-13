package com.example;

import io.micronaut.http.annotation.Controller;
import microservice.a.example.api.DefaultApi;

@Controller("/demo")
public class TestController implements DefaultApi {
    @Override
    public String indexPart(String grantType, String clientId) {
        return String.format("Grant Type: %s - Client Id %s", grantType, clientId);
    }
}

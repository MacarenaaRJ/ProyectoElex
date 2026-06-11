package com.justiciaSpring.jwt;

public class TokenRequest {
    private String token;

    // Constructor vacío
    public TokenRequest() {
    }

    // Constructor con parámetros
    public TokenRequest(String token) {
        this.token = token;
    }

    // Getter
    public String getToken() {
        return token;
    }

    // Setter
    public void setToken(String token) {
        this.token = token;
    }
}

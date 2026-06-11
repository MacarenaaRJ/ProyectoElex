package com.justiciaSpring.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.justiciaSpring.exceptions.InvalidTokenException;
import com.justiciaSpring.jwt.AuthResponse;
import com.justiciaSpring.jwt.LoginRequest;
import com.justiciaSpring.jwt.RegisterRequest;
import com.justiciaSpring.jwt.TokenRequest;
import com.justiciaSpring.jwtUser.ErrorMessage;
import com.justiciaSpring.services.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            AuthResponse response = authService.login(request);
            return ResponseEntity.ok(response);
        } catch (UsernameNotFoundException ex) {
            ErrorMessage errorResponse = new ErrorMessage("Usuario no encontrado", HttpStatus.UNAUTHORIZED.value());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
        } catch (BadCredentialsException ex) {
            ErrorMessage errorResponse = new ErrorMessage("Contraseña incorrecta", HttpStatus.UNAUTHORIZED.value());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
        }
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<?> refreshToken(@RequestHeader("Authorization") String authToken) {
        try {
            // Eliminar el prefijo "Bearer " si está presente
            String token = authToken.startsWith("Bearer ") ? authToken.substring(7) : authToken;

            AuthResponse response = authService.refreshToken(token);
            return ResponseEntity.ok(response);
        } catch (InvalidTokenException ex) {
            ErrorMessage errorResponse = new ErrorMessage("Token inválido", HttpStatus.UNAUTHORIZED.value());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
        } catch (UsernameNotFoundException ex) {
            ErrorMessage errorResponse = new ErrorMessage("Usuario no encontrado", HttpStatus.UNAUTHORIZED.value());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
        }
        // Otros manejos de excepciones según sea necesario
    }

    @PostMapping(value = "register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        System.out.println(request.getFirstName());
        System.out.println(request.getCountry());
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody TokenRequest tokenRequest) {
        authService.logout(tokenRequest.getToken());
        return ResponseEntity.ok().build();
    }


}

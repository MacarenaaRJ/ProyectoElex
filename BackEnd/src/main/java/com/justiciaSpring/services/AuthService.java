package com.justiciaSpring.services;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.justiciaSpring.exceptions.InvalidTokenException;
import com.justiciaSpring.jwt.AuthResponse;
import com.justiciaSpring.jwt.LoginRequest;
import com.justiciaSpring.jwt.RegisterRequest;
import com.justiciaSpring.jwtUser.Role;
import com.justiciaSpring.jwtUser.User;
import com.justiciaSpring.jwtUser.UserData;
import com.justiciaSpring.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final ConcurrentHashMap<String, Boolean> tokenBlacklist = new ConcurrentHashMap<>();
    private final TokenBlacklistService tokenBlacklistService;

    public void blacklistToken(String token) {
        tokenBlacklist.put(token, true);
    }

    public boolean isTokenBlacklisted(String token) {
        return tokenBlacklist.containsKey(token);
    }
    
    public AuthResponse login(LoginRequest request) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Contraseña incorrecta");
        }

        User user = userRepository.findByUsername(request.getUsername())
                            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        String token = jwtService.geToken(user);
        UserData userData = UserData.builder()
            .userName(user.getUsername())
            .firstName(user.getFirstname())
            .lastName(user.getLastname())
            .country(user.getCountry())
            .id(user.getId())
            .role(user.getRole().toString())
            .build();

        return AuthResponse.builder()
            .token(token)
            .userData(userData)
            .build();
    }

    public AuthResponse refreshToken(String existingToken) {
        // Verificar la validez del token existente. 
        // Esto podría implicar comprobar si el token está expirado, revocado, etc.
        if (!jwtService.isTokenValid(existingToken)) {
            throw new InvalidTokenException("Token inválido");
        }
    
        // Extraer el nombre de usuario del token
        String username = jwtService.getUsernameFromToken(existingToken);
    
        // Buscar al usuario por nombre de usuario
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
    
        // Generar un nuevo token
        String newToken = jwtService.generateToken(user);
    
        // Crear UserData
        UserData userData = UserData.builder()
            .userName(user.getUsername())
            .firstName(user.getFirstname())
            .lastName(user.getLastname())
            .country(user.getCountry())
            .id(user.getId())
            .role(user.getRole().toString())
            .build();
    
        // Devolver el nuevo token y los datos del usuario
        return AuthResponse.builder()
            .token(newToken)
            .userData(userData)
            .build();
    }
    

    public AuthResponse register(RegisterRequest request) {
        User user = User.builder()
            .username(request.getUsername())
            .password(passwordEncoder.encode( request.getPassword()))
            .firstname(request.getFirstName())
            .lastname(request.getLastName())
            .country(request.getCountry())
            .role(Role.USER)
            .build();
        
        userRepository.save(user);

        return AuthResponse.builder()
            .token(jwtService.geToken(user))
            .build();
    }

    public void logout(String token) {
        tokenBlacklistService.blacklistToken(token);
    }

}

package com.phegon.PhegonAirline.exceptions;

import com.phegon.PhegonAirline.dtos.Response;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

// Déclare cette classe comme un composant Spring.
@Component

// Génère automatiquement le constructeur pour l'injection des dépendances.
@RequiredArgsConstructor
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

    // Permet de convertir les objets Java en JSON.
    private final ObjectMapper objectMapper;

    @Override
    // Méthode appelée lorsqu'un utilisateur non authentifié
    // tente d'accéder à une ressource protégée.
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException)
            throws IOException, ServletException {

        // Création d'une réponse d'erreur avec le statut HTTP 401 (Unauthorized).
        Response<?> errorResponse = Response.builder()
                .statusCode(HttpStatus.UNAUTHORIZED.value())
                .message(authException.getMessage())
                .build();

        // Définition du format de la réponse : JSON.
        response.setContentType("application/json");

        // Définition du statut HTTP 401 : utilisateur non authentifié.
        response.setStatus(HttpStatus.UNAUTHORIZED.value());

        // Conversion de l'objet Java en JSON et envoi de la réponse au client.
        response.getWriter().write(objectMapper.writeValueAsString(errorResponse));
    }
}
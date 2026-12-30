package com.phegon.PhegonAirline.exceptions;

import com.phegon.PhegonAirline.dtos.Response;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

// Déclare cette classe comme un composant Spring.
@Component

// Génère automatiquement le constructeur pour injecter les dépendances finales.
@RequiredArgsConstructor
public class CustomAccessDenialHandler implements AccessDeniedHandler {

    // Permet de convertir les objets Java en JSON.
    private final ObjectMapper objectMapper;

    @Override
    // Méthode appelée lorsqu'un utilisateur authentifié
    // tente d'accéder à une ressource sans les autorisations nécessaires.
    public void handle(HttpServletRequest request,
                       HttpServletResponse response,
                       AccessDeniedException accessDeniedException)
            throws IOException, ServletException {

        // Création d'une réponse d'erreur avec le statut HTTP 403 (Forbidden).
        Response<?> errorResponse = Response.builder()
                .statusCode(HttpStatus.FORBIDDEN.value())
                .message(accessDeniedException.getMessage())
                .build();

        // Définition du format de la réponse : JSON.
        response.setContentType("application/json");

        // Définition du statut HTTP 403 : accès interdit.
        response.setStatus(HttpStatus.FORBIDDEN.value());

        // Conversion de l'objet Java en JSON et envoi de la réponse au client.
        response.getWriter().write(objectMapper.writeValueAsString(errorResponse));
    }
}
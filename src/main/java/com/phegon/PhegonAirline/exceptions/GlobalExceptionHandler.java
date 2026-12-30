package com.phegon.PhegonAirline.exceptions;

// Importation de la classe Response utilisée pour structurer les réponses HTTP
import com.phegon.PhegonAirline.dtos.Response;
// Importation des classes nécessaires à la gestion des statuts HTTP
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
// Permet de déclarer une classe globale de gestion des exceptions
import org.springframework.web.bind.annotation.ControllerAdvice;
// Permet de définir une méthode chargée de traiter une exception spécifique
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Gestionnaire global des exceptions non prévues.
     *
     * @param ex l'exception déclenchée dans l'application
     * @return une réponse HTTP contenant le code 500 et le message d'erreur
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Response<?>> handleAllUnknowExceptions(Exception ex) {
        // Création d'un objet Response contenant les informations de l'erreur
      Response<?> response = Response.builder()
              // Définition du code HTTP 500 (Internal Server Error)
              .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
              // Récupération du message de l'exception
              .message(ex.getMessage())
              // Construction de l'objet Response
              .build();
        // Retourne la réponse avec le statut HTTP 500
      return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Response<?>> handleNotFoundExceptions(Exception ex) {

        Response<?> response = Response.builder()
                .statusCode(HttpStatus.NOT_FOUND.value())
                .message(ex.getMessage())
                .build();

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Response<?>> handleBadRequestExceptions(Exception ex) {

        Response<?> response = Response.builder()
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .message(ex.getMessage())
                .build();

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}

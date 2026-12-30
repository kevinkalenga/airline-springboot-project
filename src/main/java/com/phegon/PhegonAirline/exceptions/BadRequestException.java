package com.phegon.PhegonAirline.exceptions;

// Exception personnalisée permettant de signaler une requête invalide.
// Elle hérite de RuntimeException et transmet un message d'erreur.
public class BadRequestException extends RuntimeException{
    // Constructeur permettant de définir le message de l'exception.
    public BadRequestException(String ex) {
        super(ex);
    }
}

package com.phegon.PhegonAirline.exceptions;

// Exception personnalisée permettant de signaler qu'une ressource demandée est introuvable.
// Elle hérite de RuntimeException et transmet un message d'erreur.
public class NotFoundException extends RuntimeException {
    // Constructeur permettant de définir le message de l'exception.
    public NotFoundException(String ex) {
        super(ex);
    }
}

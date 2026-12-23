package com.phegon.PhegonAirline.dtos;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoleDTO {
    // Un DTO (Data Transfer Object) permet de transférer des données
    // entre les différentes couches de l'application.
    // Il sert à exposer uniquement les informations nécessaires,
    // sans communiquer directement l'entité de la base de données.
    // Il permet également de contrôler les données reçues et envoyées
    // par l'API (requêtes et réponses).

    private Long id;
    private String name;
}

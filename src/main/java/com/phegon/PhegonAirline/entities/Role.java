package com.phegon.PhegonAirline.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "roles")
@AllArgsConstructor
@NoArgsConstructor
public class Role {
    // Une entité (@Entity) représente une table dans la base de données.
    // Chaque attribut correspond généralement à une colonne de la table.
    // Chaque instance de l'entité représente une ligne (enregistrement).
    // @Id définit la clé primaire de la table.
    // JPA/Hibernate assure le mapping entre les objets Java et les tables de la base de données.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;
}

package com.phegon.PhegonAirline.repo;

import com.phegon.PhegonAirline.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {

    // Le Repository est une interface qui permet d'interagir avec la base de données.
    // Il assure l'accès aux données (CRUD : créer, lire, modifier, supprimer).
    // Spring Data JPA fournit automatiquement les méthodes de base.
    // Il permet de séparer la logique d'accès aux données de la logique métier.

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    // Recherche les utilisateurs possédant un rôle donné.
    // @Query définit une requête JPQL personnalisée.
    // JOIN permet de parcourir les rôles associés à chaque utilisateur.
    // @Param transmet le nom du rôle à la requête.
    @Query("SELECT u FROM User u JOIN u.roles r WHERE r.name = :roleName")
    List<User> findByRoleName(@Param("roleName") String roleName);
}

package com.pharmacie.gestion_pharmacie.repositories;

import com.pharmacie.gestion_pharmacie.entites.Fournisseur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FournisseurRepository extends JpaRepository<Fournisseur, Long> {

    // Recherche de fournisseurs par nom (contient)
    List<Fournisseur> findByNomContaining(String nom);

    // Recherche de fournisseurs par contact
    List<Fournisseur> findByContactContaining(String contact);
}
package com.pharmacie.gestion_pharmacie.repositories;

import com.pharmacie.gestion_pharmacie.entites.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    // Recherche par nom (contient)
    List<Produit> findByNomContaining(String nom);

    // Recherche par catégorie
    List<Produit> findByCategorieId(Long categorieId);

    // Recherche par fournisseur
    List<Produit> findByFournisseurId(Long fournisseurId);

    // Produits expirant bientôt
    @Query("SELECT p FROM Produit p WHERE p.dateExpiration <= CURRENT_DATE")
    List<Produit> findProduitsExpires();
}
package com.pharmacie.gestion_pharmacie.repositories;

import com.pharmacie.gestion_pharmacie.entites.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Long> {
}
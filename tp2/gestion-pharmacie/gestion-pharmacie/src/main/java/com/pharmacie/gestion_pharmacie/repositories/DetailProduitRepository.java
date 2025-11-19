package com.pharmacie.gestion_pharmacie.repositories;

import com.pharmacie.gestion_pharmacie.entites.DetailProduit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailProduitRepository extends JpaRepository<DetailProduit, Long> {
}

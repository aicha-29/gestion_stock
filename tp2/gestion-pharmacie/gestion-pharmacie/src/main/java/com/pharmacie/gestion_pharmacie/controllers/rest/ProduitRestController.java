package com.pharmacie.gestion_pharmacie.controllers.rest;

import com.pharmacie.gestion_pharmacie.entites.Produit;
import com.pharmacie.gestion_pharmacie.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/produits")
@CrossOrigin(origins = "http://localhost:8080")
public class ProduitRestController {

    @Autowired
    private ProduitRepository produitRepository;

    // GET all products
    @GetMapping
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    // GET product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Produit> getProduitById(@PathVariable Long id) {
        Optional<Produit> produit = produitRepository.findById(id);
        return produit.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST create product
    @PostMapping
    public ResponseEntity<Produit> createProduit(@RequestBody Produit produit) {
        // Sauvegarder le détail produit d'abord si présent
        if (produit.getDetailProduit() != null) {
            produit.getDetailProduit().setProduit(produit);
        }

        Produit savedProduit = produitRepository.save(produit);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduit);
    }

    // PUT update product
    @PutMapping("/{id}")
    public ResponseEntity<Produit> updateProduit(@PathVariable Long id, @RequestBody Produit produitDetails) {
        Optional<Produit> optionalProduit = produitRepository.findById(id);

        if (optionalProduit.isPresent()) {
            Produit produit = optionalProduit.get();

            // Mettre à jour les champs de base
            produit.setNom(produitDetails.getNom());
            produit.setDescription(produitDetails.getDescription());
            produit.setPrix(produitDetails.getPrix());
            produit.setCodeBarre(produitDetails.getCodeBarre());
            produit.setDateExpiration(produitDetails.getDateExpiration());

            // Mettre à jour les relations
            produit.setCategorie(produitDetails.getCategorie());
            produit.setFournisseur(produitDetails.getFournisseur());

            // Mettre à jour le détail produit
            if (produitDetails.getDetailProduit() != null) {
                if (produit.getDetailProduit() != null) {
                    produit.getDetailProduit().setFabricant(produitDetails.getDetailProduit().getFabricant());
                    produit.getDetailProduit().setPaysOrigine(produitDetails.getDetailProduit().getPaysOrigine());
                    produit.getDetailProduit().setComposition(produitDetails.getDetailProduit().getComposition());
                    produit.getDetailProduit().setDosage(produitDetails.getDetailProduit().getDosage());
                    produit.getDetailProduit().setIndications(produitDetails.getDetailProduit().getIndications());
                } else {
                    produit.setDetailProduit(produitDetails.getDetailProduit());
                    produit.getDetailProduit().setProduit(produit);
                }
            }

            // Mettre à jour les tags
            produit.setTags(produitDetails.getTags());

            Produit updatedProduit = produitRepository.save(produit);
            return ResponseEntity.ok(updatedProduit);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduit(@PathVariable Long id) {
        if (produitRepository.existsById(id)) {
            produitRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Additional endpoints
    @GetMapping("/search")
    public List<Produit> searchProduits(@RequestParam String nom) {
        return produitRepository.findByNomContaining(nom);
    }

    @GetMapping("/categorie/{categorieId}")
    public List<Produit> getProduitsByCategorie(@PathVariable Long categorieId) {
        return produitRepository.findByCategorieId(categorieId);
    }

    @GetMapping("/fournisseur/{fournisseurId}")
    public List<Produit> getProduitsByFournisseur(@PathVariable Long fournisseurId) {
        return produitRepository.findByFournisseurId(fournisseurId);
    }

    @GetMapping("/expires")
    public List<Produit> getProduitsExpires() {
        return produitRepository.findProduitsExpires();
    }
}
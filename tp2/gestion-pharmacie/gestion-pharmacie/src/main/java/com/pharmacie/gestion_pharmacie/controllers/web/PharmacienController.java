package com.pharmacie.gestion_pharmacie.controllers.web;

import com.pharmacie.gestion_pharmacie.entites.Produit;
import com.pharmacie.gestion_pharmacie.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/pharmacien")
@PreAuthorize("hasRole('PHARMACIEN')")
public class PharmacienController {

    @Autowired
    private ProduitRepository produitRepository;

    @GetMapping("/dashboard")
    public String pharmacienDashboard(Model model) {
        List<Produit> produits = produitRepository.findAll();
        long stockFaible = produits.stream()
                .filter(p -> p.getNom().contains("Bétadine")) // Exemple de filtre
                .count();

        model.addAttribute("produits", produits);
        model.addAttribute("totalProduits", produits.size());
        model.addAttribute("stockFaible", stockFaible);
        return "pharmacien/dashboard";
    }

    @GetMapping("/stock")
    public String gestionStock(Model model) {
        List<Produit> produits = produitRepository.findAll();
        model.addAttribute("produits", produits);
        return "pharmacien/stock";
    }

    @GetMapping("/ventes")
    public String gestionVentes() {
        return "pharmacien/ventes";
    }
}
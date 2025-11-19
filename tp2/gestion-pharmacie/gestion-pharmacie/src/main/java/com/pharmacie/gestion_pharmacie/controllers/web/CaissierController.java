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
@RequestMapping("/caissier")
@PreAuthorize("hasRole('CAISSIER')")
public class CaissierController {

    @Autowired
    private ProduitRepository produitRepository;

    @GetMapping("/dashboard")
    public String caissierDashboard(Model model) {
        List<Produit> produits = produitRepository.findAll();
        model.addAttribute("produits", produits);
        return "caissier/dashboard";
    }

    @GetMapping("/caisse")
    public String interfaceCaisse(Model model) {
        List<Produit> produits = produitRepository.findAll();
        model.addAttribute("produits", produits);
        return "caissier/caisse";
    }

    @GetMapping("/historique")
    public String historiqueVentes() {
        return "caissier/historique";
    }
}
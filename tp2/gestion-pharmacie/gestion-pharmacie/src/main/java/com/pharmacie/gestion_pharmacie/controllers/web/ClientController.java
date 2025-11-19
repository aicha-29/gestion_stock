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
@RequestMapping("/client")
@PreAuthorize("hasRole('CLIENT')")
public class ClientController {

    @Autowired
    private ProduitRepository produitRepository;

    @GetMapping("/dashboard")
    public String clientDashboard(Model model) {
        List<Produit> produits = produitRepository.findAll();
        model.addAttribute("produits", produits);
        return "client/dashboard";
    }

    @GetMapping("/catalogue")
    public String catalogueProduits(Model model) {
        List<Produit> produits = produitRepository.findAll();
        model.addAttribute("produits", produits);
        return "client/catalogue";
    }

    @GetMapping("/ordonnance")
    public String produitsOrdonnance(Model model) {
        List<Produit> produits = produitRepository.findAll();
        model.addAttribute("produits", produits);
        return "client/ordonnance";
    }
}
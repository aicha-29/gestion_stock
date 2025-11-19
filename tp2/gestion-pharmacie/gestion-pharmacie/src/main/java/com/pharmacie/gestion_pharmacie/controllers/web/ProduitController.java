package com.pharmacie.gestion_pharmacie.controllers.web;

import com.pharmacie.gestion_pharmacie.entites.Produit;
import com.pharmacie.gestion_pharmacie.repositories.CategorieRepository;
import com.pharmacie.gestion_pharmacie.repositories.FournisseurRepository;
import com.pharmacie.gestion_pharmacie.repositories.ProduitRepository;
import com.pharmacie.gestion_pharmacie.repositories.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/produits")
public class ProduitController {

    @Autowired
    private ProduitRepository produitRepository;

    @Autowired
    private CategorieRepository categorieRepository;

    @Autowired
    private FournisseurRepository fournisseurRepository;

    @Autowired
    private TagRepository tagRepository;

    // Page d'accueil - Liste des produits
    @GetMapping
    public String listProduits(Model model) {
        List<Produit> produits = produitRepository.findAll();
        model.addAttribute("produits", produits);
        return "produits/list";
    }

    // Formulaire d'ajout
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("produit", new Produit());
        model.addAttribute("categories", categorieRepository.findAll());
        model.addAttribute("fournisseurs", fournisseurRepository.findAll());
        model.addAttribute("tags", tagRepository.findAll());
        return "produits/form";
    }

    // Formulaire de modification
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Produit> produit = produitRepository.findById(id);
        if (produit.isPresent()) {
            model.addAttribute("produit", produit.get());
            model.addAttribute("categories", categorieRepository.findAll());
            model.addAttribute("fournisseurs", fournisseurRepository.findAll());
            model.addAttribute("tags", tagRepository.findAll());
            return "produits/form";
        } else {
            return "redirect:/produits";
        }
    }

    // Sauvegarder (ajout ou modification)
    @PostMapping("/save")
    public String saveProduit(@ModelAttribute Produit produit) {
        // Sauvegarder le détail produit d'abord si présent
        if (produit.getDetailProduit() != null) {
            produit.getDetailProduit().setProduit(produit);
        }

        produitRepository.save(produit);
        return "redirect:/produits";
    }

    // Supprimer un produit
    @GetMapping("/delete/{id}")
    public String deleteProduit(@PathVariable Long id) {
        produitRepository.deleteById(id);
        return "redirect:/produits";
    }

    // Recherche de produits
    @GetMapping("/search")
    public String searchProduits(@RequestParam String searchTerm, Model model) {
        List<Produit> produits = produitRepository.findByNomContaining(searchTerm);
        model.addAttribute("produits", produits);
        model.addAttribute("searchTerm", searchTerm);
        return "produits/list";
    }
}
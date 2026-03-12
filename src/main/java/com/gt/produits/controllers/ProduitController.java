package com.gt.produits.controllers;

import com.gt.produits.entities.Produit;
import com.gt.produits.service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Date;
import java.util.List;

/**
 * ProduitController — Presentation Layer
 *
 * @Controller marks this as an MVC controller (returns view names, not JSON).
 * Uses Thymeleaf templates stored in src/main/resources/templates/
 *
 * URL mapping:
 *   GET  /produits            → list all products
 *   GET  /produits/new        → show create form
 *   POST /produits/save       → save new product
 *   GET  /produits/edit/{id}  → show edit form
 *   POST /produits/update     → update existing product
 *   GET  /produits/delete/{id}→ delete product
 *   GET  /produits/search     → search by keyword
 */
@Controller
@RequestMapping("/produits")
public class ProduitController {

    @Autowired
    private ProduitService produitService;

    // ---- LIST ALL ----
    @GetMapping
    public String listProduits(Model model) {
        List<Produit> produits = produitService.getAllProduits();
        model.addAttribute("produits", produits);
        model.addAttribute("title", "Liste des Produits");
        return "produits/list";
    }

    // ---- SHOW CREATE FORM ----
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("produit", new Produit());
        model.addAttribute("title", "Nouveau Produit");
        return "produits/form";
    }

    // ---- SAVE NEW PRODUCT ----
    @PostMapping("/save")
    public String saveProduit(@ModelAttribute("produit") Produit produit,
                              BindingResult result,
                              Model model) {
        // Manually validate only the fields we care about
        if (produit.getNomProduit() == null || produit.getNomProduit().trim().isEmpty()) {
            result.rejectValue("nomProduit", "error.produit", "Le nom du produit est obligatoire");
        }
        if (produit.getPrixProduit() == null) {
            result.rejectValue("prixProduit", "error.produit", "Le prix est obligatoire");
        }
        if (result.hasErrors()) {
            model.addAttribute("title", "Nouveau Produit");
            return "produits/form";
        }
        produit.setDateProduit(new Date());
        produitService.saveProduit(produit);
        return "redirect:/produits";
    }

    // ---- SHOW EDIT FORM ----
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Produit produit = produitService.getProduit(id);
        model.addAttribute("produit", produit);
        model.addAttribute("title", "Modifier le Produit");
        return "produits/form";
    }

    // ---- UPDATE PRODUCT ----
    @PostMapping("/update")
    public String updateProduit(@ModelAttribute("produit") Produit produit,
                                BindingResult result,
                                Model model) {
        if (produit.getNomProduit() == null || produit.getNomProduit().trim().isEmpty()) {
            result.rejectValue("nomProduit", "error.produit", "Le nom du produit est obligatoire");
        }
        if (produit.getPrixProduit() == null) {
            result.rejectValue("prixProduit", "error.produit", "Le prix est obligatoire");
        }
        if (result.hasErrors()) {
            model.addAttribute("title", "Modifier le Produit");
            return "produits/form";
        }
        produit.setDateProduit(new Date());
        produitService.updateProduit(produit);
        return "redirect:/produits";
    }

    // ---- DELETE ----
    @GetMapping("/delete/{id}")
    public String deleteProduit(@PathVariable Long id) {
        produitService.deleteProduitById(id);
        return "redirect:/produits";
    }

    // ---- SEARCH ----
    @GetMapping("/search")
    public String searchProduits(@RequestParam(value = "keyword", defaultValue = "") String keyword,
                                 Model model) {
        List<Produit> produits = produitService.findByKeyword(keyword);
        model.addAttribute("produits", produits);
        model.addAttribute("keyword", keyword);
        model.addAttribute("title", "Résultats de recherche");
        return "produits/list";
    }

    // ---- VIEW DETAIL ----
    @GetMapping("/{id}")
    public String viewProduit(@PathVariable Long id, Model model) {
        Produit produit = produitService.getProduit(id);
        model.addAttribute("produit", produit);
        model.addAttribute("title", "Détail du Produit");
        return "produits/detail";
    }
}
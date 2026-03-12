package com.gt.produits.controllers;

import com.gt.produits.entities.Produit;
import com.gt.produits.service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/produits")
@CrossOrigin(origins = "http://localhost:4200")
public class ProduitRestController {

    @Autowired
    private ProduitService produitService;

    private final String UPLOAD_DIR = "src/main/resources/static/uploads/products/";

    @GetMapping
    public List<Produit> getAllProduits() {
        return produitService.getAllProduits();
    }

    @GetMapping("/{id}")
    public Produit getProduit(@PathVariable("id") Long id) {
        return produitService.getProduit(id);
    }

    @PostMapping
    public Produit saveProduit(@RequestBody Produit produit) {
        if (produit.getDateProduit() == null) {
            produit.setDateProduit(new Date());
        }
        return produitService.saveProduit(produit);
    }

    @PutMapping("/{id}")
    public Produit updateProduit(@PathVariable("id") Long id, @RequestBody Produit produit) {
        produit.setIdProduit(id);
        return produitService.updateProduit(produit);
    }

    @DeleteMapping("/{id}")
    public void deleteProduit(@PathVariable("id") Long id) {
        produitService.deleteProduitById(id);
    }

    @GetMapping("/search")
    public List<Produit> searchProduits(@RequestParam("keyword") String keyword) {
        return produitService.findByKeyword(keyword);
    }

    @PostMapping("/upload")
    public Map<String, String> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            // Ensure directory exists
            Path root = Paths.get(UPLOAD_DIR);
            if (!Files.exists(root)) {
                Files.createDirectories(root);
            }

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Files.copy(file.getInputStream(), root.resolve(fileName));

            return Collections.singletonMap("fileName", fileName);
        } catch (IOException e) {
            throw new RuntimeException("Could not store the file. Error: " + e.getMessage());
        }
    }
}

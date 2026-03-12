package com.gt.produits;

import com.gt.produits.entities.Produit;
import com.gt.produits.repos.ProduitRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.List;

/**
 * ProduitsApplicationTests — CRUD Test Class
 *
 * @SpringBootTest loads the full Spring context for integration testing.
 * @Autowired injects ProduitRepository (Spring IoC Dependency Injection).
 *
 * Run each method individually via: Right-click → Run As → JUnit Test
 */
@SpringBootTest
class ProduitsApplicationTests {

    @Autowired
    private ProduitRepository produitRepository;

    // ---- 1. CREATE ----
    @Test
    public void testCreateProduit() {
        Produit prod = new Produit("PC Dell", 2200.500, new Date());
        prod.setImageUrl("test_image.jpg");
        produitRepository.save(prod);
        System.out.println("Produit créé : " + prod);
    }

    // ---- 2. READ (find by id) ----
    @Test
    public void testFindProduit() {
        Produit p = produitRepository.findById(1L).get();
        System.out.println(p);
    }

    // ---- 3. UPDATE ----
    @Test
    public void testUpdateProduit() {
        Produit p = produitRepository.findById(1L).get();
        p.setPrixProduit(1000.0);
        produitRepository.save(p);
        System.out.println("Produit mis à jour : " + p);
    }

    // ---- 4. DELETE ----
    @Test
    public void testDeleteProduit() {
        produitRepository.deleteById(1L);
        System.out.println("Produit supprimé.");
    }

    // ---- 5. LIST ALL ----
    @Test
    public void testListerTousProduits() {
        List<Produit> prods = produitRepository.findAll();
        for (Produit p : prods) {
            System.out.println(p);
        }
    }

    // ---- 6. SEARCH by keyword ----
    @Test
    public void testSearchProduit() {
        List<Produit> prods = produitRepository.findByNomProduitContains("Dell");
        for (Produit p : prods) {
            System.out.println(p);
        }
    }
}

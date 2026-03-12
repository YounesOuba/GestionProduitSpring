package com.gt.produits.service;

import com.gt.produits.entities.Produit;
import java.util.List;

/**
 * ProduitService — Service Layer Interface
 *
 * Defines all business operations for the Produit entity.
 * The Controller talks to this interface (not directly to the Repository).
 * This allows easy swapping of implementations and cleaner testing.
 */
public interface ProduitService {

    Produit saveProduit(Produit p);

    Produit updateProduit(Produit p);

    void deleteProduit(Produit p);

    void deleteProduitById(Long id);

    Produit getProduit(Long id);

    List<Produit> getAllProduits();

    List<Produit> findByKeyword(String keyword);
}

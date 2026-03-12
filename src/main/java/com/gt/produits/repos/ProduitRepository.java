package com.gt.produits.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gt.produits.entities.Produit;
import java.util.List;

/**
 * ProduitRepository — Persistence Layer
 *
 * Extends JpaRepository which provides all CRUD operations automatically:
 *   save(entity)         → INSERT / UPDATE
 *   findById(id)         → SELECT by PK
 *   findAll()            → SELECT all
 *   deleteById(id)       → DELETE by PK
 *   delete(entity)       → DELETE by entity
 *   count()              → COUNT
 *
 * No implementation needed — Spring Data generates it at runtime.
 *
 * Generic parameters: <EntityClass, IdType>
 */
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    // Custom query method — Spring derives the SQL from the method name
    List<Produit> findByNomProduitContains(String keyword);

    // Find products cheaper than a given price
    List<Produit> findByPrixProduitLessThan(Double prix);

}

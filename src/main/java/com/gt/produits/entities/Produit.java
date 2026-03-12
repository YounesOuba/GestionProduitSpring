package com.gt.produits.entities;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "produits")
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProduit;

    @Column(nullable = false)
    private String nomProduit;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private Double prixProduit;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateProduit;

    @Column
    private Integer quantite;

    @Column
    private String imageUrl;

    // Constructors
    public Produit() {
    }

    public Produit(String nomProduit, Double prixProduit, Date dateProduit) {
        this.nomProduit = nomProduit;
        this.prixProduit = prixProduit;
        this.dateProduit = dateProduit;
    }

    public Produit(String nomProduit, String description, Double prixProduit, Date dateProduit, Integer quantite, String imageUrl) {
        this.nomProduit = nomProduit;
        this.description = description;
        this.prixProduit = prixProduit;
        this.dateProduit = dateProduit;
        this.quantite = quantite;
        this.imageUrl = imageUrl;
    }

    // Getters and Setters
    public Long getIdProduit() {
        return idProduit;
    }

    public void setIdProduit(Long idProduit) {
        this.idProduit = idProduit;
    }

    public String getNomProduit() {
        return nomProduit;
    }

    public void setNomProduit(String nomProduit) {
        this.nomProduit = nomProduit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrixProduit() {
        return prixProduit;
    }

    public void setPrixProduit(Double prixProduit) {
        this.prixProduit = prixProduit;
    }

    public Date getDateProduit() {
        return dateProduit;
    }

    public void setDateProduit(Date dateProduit) {
        this.dateProduit = dateProduit;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @Override
    public String toString() {
        return "Produit{" +
                "idProduit=" + idProduit +
                ", nomProduit='" + nomProduit + '\'' +
                ", description='" + description + '\'' +
                ", prixProduit=" + prixProduit +
                ", dateProduit=" + dateProduit +
                ", quantite=" + quantite +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }
}
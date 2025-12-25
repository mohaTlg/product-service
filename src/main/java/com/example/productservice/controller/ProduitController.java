package com.example.productservice.controller;

import com.example.productservice.model.Produit;
import com.example.productservice.repository.ProduitRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/produits")
public class ProduitController {

    private final ProduitRepository repository;

    // Injection de dépendance via le constructeur
    public ProduitController(ProduitRepository repository) {
        this.repository = repository;
    }

    // GET /produits : Liste tout
    @GetMapping
    public List<Produit> listerProduits() {
        return repository.findAll();
    }

    // POST /produits : Ajoute un produit
    @PostMapping
    public Produit ajouterProduit(@RequestBody Produit produit) {
        return repository.save(produit);
    }
}
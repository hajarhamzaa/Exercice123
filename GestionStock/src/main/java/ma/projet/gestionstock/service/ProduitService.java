package ma.projet.gestionstock.service;

import ma.projet.gestionstock.entity.Produit;
import ma.projet.gestionstock.repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ProduitService {

    @Autowired
    private ProduitRepository produitRepository;

    public List<Produit> getProduitsByCategorie(Integer categorieId) {
        return produitRepository.findByCategorieId(categorieId);
    }

    public List<Produit> getProduitsByDateRange(Date startDate, Date endDate) {
        return produitRepository.findProduitsByDateRange(startDate, endDate);
    }

    public List<Produit> getProduitsByCommande(Integer commandeId) {
        return produitRepository.findProduitsByCommande(commandeId);
    }

    public List<Produit> getProduitsPrixSuperieurA100() {
        return produitRepository.findProduitsPrixSuperieurA100();
    }
}
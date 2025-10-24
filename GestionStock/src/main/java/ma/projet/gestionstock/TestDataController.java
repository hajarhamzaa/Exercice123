package ma.projet.gestionstock;

import ma.projet.gestionstock.entity.*;
import ma.projet.gestionstock.repository.*;
import ma.projet.gestionstock.service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RestController
public class TestDataController {

    @Autowired
    private CategorieRepository categorieRepository;
    @Autowired
    private ProduitRepository produitRepository;
    @Autowired
    private CommandeRepository commandeRepository;
    @Autowired
    private LigneCommandeProduitRepository ligneRepository;
    @Autowired
    private ProduitService produitService;

    @GetMapping("/init")
    public String init() {
        try {
            Categorie cat1 = categorieRepository.save(new Categorie("CAT001", "Ordinateurs"));
            Categorie cat2 = categorieRepository.save(new Categorie("CAT002", "Imprimantes"));

            Produit p1 = produitRepository.save(new Produit("ES12", 120f, cat1));
            Produit p2 = produitRepository.save(new Produit("ZR85", 100f, cat2));
            Produit p3 = produitRepository.save(new Produit("EE85", 200f, cat1));

            Date date = new SimpleDateFormat("dd/MM/yyyy").parse("14/03/2013");
            Commande cmd = commandeRepository.save(new Commande(date));

            ligneRepository.save(new LigneCommandeProduit(7, cmd, p1));
            ligneRepository.save(new LigneCommandeProduit(14, cmd, p2));
            ligneRepository.save(new LigneCommandeProduit(5, cmd, p3));

            return "✅ Données créées !";
        } catch (Exception e) {
            return "❌ Erreur : " + e.getMessage();
        }
    }

    @GetMapping("/test/commande")
    public List<Produit> testCommande() {
        return produitService.getProduitsByCommande(1);
    }

    @GetMapping("/test/chers")
    public List<Produit> testChers() {
        return produitService.getProduitsPrixSuperieurA100();
    }
}
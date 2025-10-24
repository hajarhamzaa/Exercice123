package ma.projet.gestionstock.repository;

import ma.projet.gestionstock.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Integer> {

    List<Produit> findByCategorieId(Integer categorieId);

    @Query("SELECT DISTINCT p FROM Produit p " +
            "JOIN p.lignesCommande lc " +
            "JOIN lc.commande c " +
            "WHERE c.date BETWEEN :start AND :end")
    List<Produit> findProduitsByDateRange(@Param("start") Date start, @Param("end") Date end);

    @Query("SELECT p FROM Produit p " +
            "JOIN p.lignesCommande lc " +
            "WHERE lc.commande.id = :commandeId")
    List<Produit> findProduitsByCommande(@Param("commandeId") Integer commandeId);

    @Query(name = "Produit.findByPrixSup100")
    List<Produit> findProduitsPrixSuperieurA100();
}

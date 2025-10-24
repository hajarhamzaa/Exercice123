package ma.projet.gestionstock.repository;

import ma.projet.gestionstock.entity.LigneCommandeProduit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LigneCommandeProduitRepository extends JpaRepository<LigneCommandeProduit, Integer> {
}
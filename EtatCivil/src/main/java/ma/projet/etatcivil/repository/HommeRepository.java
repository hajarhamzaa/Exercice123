package ma.projet.etatcivil.repository;

import ma.projet.etatcivil.entity.Homme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HommeRepository extends JpaRepository<Homme, Integer> {
}
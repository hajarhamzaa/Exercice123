package ma.projet.gestionprojets.repository;

import ma.projet.gestionprojets.entity.EmployeTache;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeTacheRepository extends JpaRepository<EmployeTache, Integer> {
}
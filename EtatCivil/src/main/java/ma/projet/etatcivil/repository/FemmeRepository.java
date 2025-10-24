package ma.projet.etatcivil.repository;

import ma.projet.etatcivil.entity.Femme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FemmeRepository extends JpaRepository<Femme, Integer> {

    @Query(name = "Mariage.findFemmesMarieesPlusDeDeuxFois")
    List<Femme> findFemmesMarieesPlusDeDeuxFois();

    @Query(value = "SELECT COUNT(*) FROM mariage WHERE femme_id = :femmeId AND dateDebut BETWEEN :startDate AND :endDate", nativeQuery = true)
    Long countEnfantsByFemmeAndDates(@Param("femmeId") Integer femmeId, @Param("startDate") java.util.Date startDate, @Param("endDate") java.util.Date endDate);
}
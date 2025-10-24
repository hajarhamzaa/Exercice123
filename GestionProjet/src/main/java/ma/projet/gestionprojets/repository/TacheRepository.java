package ma.projet.gestionprojets.repository;

import ma.projet.gestionprojets.entity.Projet;
import ma.projet.gestionprojets.entity.Tache;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface TacheRepository extends JpaRepository<Tache, Integer> {

    @Query("SELECT t FROM Tache t " +
            "JOIN t.employeTaches et " +
            "WHERE et.employe.id = :employeId AND et.dateFinReelle IS NOT NULL")
    List<Tache> findTachesRealiseesByEmploye(@Param("employeId") Integer employeId);

    @Query("SELECT p FROM Projet p " +
            "WHERE p.chefProjet.id = :employeId")
    List<Projet> findProjetsGeresByEmploye(@Param("employeId") Integer employeId);

    @Query("SELECT t FROM Tache t " +
            "WHERE t.projet.id = :projetId")
    List<Tache> findTachesPlanifieesByProjet(@Param("projetId") Integer projetId);

    @Query("SELECT t FROM Tache t " +
            "JOIN t.employeTaches et " +
            "WHERE t.projet.id = :projetId AND et.dateFinReelle IS NOT NULL")
    List<Tache> findTachesRealiseesByProjet(@Param("projetId") Integer projetId);

    @Query("SELECT t FROM Tache t " +
            "JOIN t.employeTaches et " +
            "WHERE et.dateDebutReelle BETWEEN :start AND :end OR et.dateFinReelle BETWEEN :start AND :end")
    List<Tache> findTachesRealiseesBetweenDates(@Param("start") Date start, @Param("end") Date end);

    @Query(name = "Tache.findByPrixSup1000")
    List<Tache> findTachesPrixSuperieurA1000();
}
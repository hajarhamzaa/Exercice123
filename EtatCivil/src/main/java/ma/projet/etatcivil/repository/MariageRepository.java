package ma.projet.etatcivil.repository;

import ma.projet.etatcivil.entity.Mariage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface MariageRepository extends JpaRepository<Mariage, Integer> {

    @Query("SELECT m FROM Mariage m WHERE m.homme.id = :hommeId AND m.dateFin IS NULL")
    List<Mariage> findMariagesEnCoursByHomme(@Param("hommeId") Integer hommeId);

    @Query("SELECT m FROM Mariage m WHERE m.homme.id = :hommeId AND m.dateFin IS NOT NULL")
    List<Mariage> findMariagesEchouesByHomme(@Param("hommeId") Integer hommeId);

    @Query("SELECT m FROM Mariage m WHERE m.homme.id = :hommeId AND m.dateDebut BETWEEN :startDate AND :endDate")
    List<Mariage> findMariagesByHommeAndDates(@Param("hommeId") Integer hommeId, @Param("startDate") Date startDate, @Param("endDate") Date endDate);
}
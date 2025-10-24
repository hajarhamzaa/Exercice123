package ma.projet.etatcivil.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.*;
import ma.projet.etatcivil.entity.Homme;
import ma.projet.etatcivil.entity.Mariage;
import ma.projet.etatcivil.repository.HommeRepository;
import ma.projet.etatcivil.repository.MariageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class HommeService {

    @Autowired
    private HommeRepository hommeRepository;

    @Autowired
    private EntityManager entityManager;

    public List<Homme> getHommesMariesAQuatreFemmesEntreDeuxDates(Date startDate, Date endDate) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Homme> cq = cb.createQuery(Homme.class);
        Root<Homme> root = cq.from(Homme.class);
        Join<Homme, Mariage> mariageJoin = root.join("mariages");

        Predicate datePredicate = cb.between(mariageJoin.get("dateDebut"), startDate, endDate);
        cq.select(root)
                .where(datePredicate)
                .groupBy(root)
                .having(cb.ge(cb.count(mariageJoin), 4));

        return entityManager.createQuery(cq).getResultList();
    }

    @Autowired
    private MariageRepository mariageRepository;

    public List<Mariage> getEpousesByHommeAndDates(Integer hommeId, Date startDate, Date endDate) {
        return mariageRepository.findMariagesByHommeAndDates(hommeId, startDate, endDate);
    }

    public String afficherMariagesDunHomme(Integer hommeId) {
        Homme homme = hommeRepository.findById(hommeId).orElse(null);
        if (homme == null) return "Homme non trouvé";

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Nom : %s %s%n", homme.getNom(), homme.getPrenom()));
        sb.append("Mariages En Cours :\n");

        List<Mariage> enCours = mariageRepository.findMariagesEnCoursByHomme(hommeId);
        int i = 1;
        for (Mariage m : enCours) {
            sb.append(String.format("%d. Femme : %s %s   Date Début : %td/%tm/%tY    Nbr Enfants : %d%n",
                    i++, m.getFemme().getNom(), m.getFemme().getPrenom(),
                    m.getDateDebut(), m.getDateDebut(), m.getDateDebut(),
                    m.getNbrEnfant()));
        }

        sb.append("\nMariages échoués :\n");
        List<Mariage> echoues = mariageRepository.findMariagesEchouesByHomme(hommeId);
        i = 1;
        for (Mariage m : echoues) {
            sb.append(String.format("%d. Femme : %s %s   Date Début : %td/%tm/%tY    \nDate Fin : %td/%tm/%tY    Nbr Enfants : %d%n",
                    i++, m.getFemme().getNom(), m.getFemme().getPrenom(),
                    m.getDateDebut(), m.getDateDebut(), m.getDateDebut(),
                    m.getDateFin(), m.getDateFin(), m.getDateFin(),
                    m.getNbrEnfant()));
        }

        return sb.toString();
    }
}

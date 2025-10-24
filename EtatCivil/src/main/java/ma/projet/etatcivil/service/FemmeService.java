package ma.projet.etatcivil.service;

import ma.projet.etatcivil.entity.Femme;
import ma.projet.etatcivil.repository.FemmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class FemmeService {

    @Autowired
    private FemmeRepository femmeRepository;

    public Long getNombreEnfantsEntreDeuxDates(Integer femmeId, Date startDate, Date endDate) {
        return femmeRepository.countEnfantsByFemmeAndDates(femmeId, startDate, endDate);
    }

    public List<Femme> getFemmesMarieesPlusDeDeuxFois() {
        return femmeRepository.findFemmesMarieesPlusDeDeuxFois();
    }

    // Méthode avec Criteria API (pour les hommes mariés à 4 femmes)
    public List<Femme> getHommesMariesAQuatreFemmesEntreDeuxDates(Date startDate, Date endDate) {
        // Cette méthode ne retourne pas des Femmes, mais des Hommes... donc on la déplace dans HommeService.
        // Voir plus bas pour la version correcte avec Criteria.
        return null;
    }
}

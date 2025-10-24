package ma.projet.gestionprojets.service;

import ma.projet.gestionprojets.entity.Projet;
import ma.projet.gestionprojets.entity.Tache;
import ma.projet.gestionprojets.repository.ProjetRepository;
import ma.projet.gestionprojets.repository.TacheRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjetService {

    @Autowired
    private ProjetRepository projetRepository;

    @Autowired
    private TacheRepository tacheRepository;

    public List<Tache> getTachesPlanifieesByProjet(Integer projetId) {
        return tacheRepository.findTachesPlanifieesByProjet(projetId);
    }

    public List<Tache> getTachesRealiseesByProjet(Integer projetId) {
        return tacheRepository.findTachesRealiseesByProjet(projetId);
    }
}

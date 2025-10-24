package ma.projet.gestionprojets.service;

import ma.projet.gestionprojets.entity.Employe;
import ma.projet.gestionprojets.entity.Projet;
import ma.projet.gestionprojets.entity.Tache;
import ma.projet.gestionprojets.repository.EmployeRepository;
import ma.projet.gestionprojets.repository.TacheRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeService {

    @Autowired
    private EmployeRepository employeRepository;

    @Autowired
    private TacheRepository tacheRepository;

    public List<Tache> getTachesRealiseesByEmploye(Integer employeId) {
        return tacheRepository.findTachesRealiseesByEmploye(employeId);
    }

    public List<Projet> getProjetsGeresByEmploye(Integer employeId) {
        return tacheRepository.findProjetsGeresByEmploye(employeId);
    }
}

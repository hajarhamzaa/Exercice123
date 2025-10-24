package ma.projet.gestionprojets.service;

import ma.projet.gestionprojets.entity.Tache;
import ma.projet.gestionprojets.repository.TacheRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class TacheService {

    @Autowired
    private TacheRepository tacheRepository;

    public List<Tache> getTachesPrixSuperieurA1000() {
        return tacheRepository.findTachesPrixSuperieurA1000();
    }

    public List<Tache> getTachesRealiseesBetweenDates(Date startDate, Date endDate) {
        return tacheRepository.findTachesRealiseesBetweenDates(startDate, endDate);
    }
}
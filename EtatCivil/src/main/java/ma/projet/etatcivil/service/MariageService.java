package ma.projet.etatcivil.service;

import ma.projet.etatcivil.entity.Mariage;
import ma.projet.etatcivil.repository.MariageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MariageService {

    @Autowired
    private MariageRepository mariageRepository;

    public List<Mariage> getAllMariages() {
        return mariageRepository.findAll();
    }
}

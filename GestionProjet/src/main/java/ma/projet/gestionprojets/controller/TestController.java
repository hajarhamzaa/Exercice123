package ma.projet.gestionprojets.controller;

import ma.projet.gestionprojets.entity.*;
import ma.projet.gestionprojets.repository.*;
import ma.projet.gestionprojets.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RestController
public class TestController {

    @Autowired
    private EmployeRepository employeRepository;
    @Autowired
    private ProjetRepository projetRepository;
    @Autowired
    private TacheRepository tacheRepository;
    @Autowired
    private EmployeTacheRepository employeTacheRepository;

    @Autowired
    private EmployeService employeService;
    @Autowired
    private ProjetService projetService;
    @Autowired
    private TacheService tacheService;

    @GetMapping("/init")
    public String initDonnees() {
        try {
            // Employés
            Employe emp1 = employeRepository.save(new Employe("Dupont", "Jean", "0612345678"));
            Employe emp2 = employeRepository.save(new Employe("Martin", "Sophie", "0687654321"));

            // Projets
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date debut1 = sdf.parse("14/01/2013");
            Date fin1 = sdf.parse("30/06/2013");
            Projet projet1 = projetRepository.save(new Projet("Gestion de stock", debut1, fin1, emp1));

            Date debut2 = sdf.parse("01/02/2013");
            Date fin2 = sdf.parse("31/08/2013");
            Projet projet2 = projetRepository.save(new Projet("Site web", debut2, fin2, emp2));

            // Tâches
            Date tacheDebut1 = sdf.parse("10/02/2013");
            Date tacheFin1 = sdf.parse("20/02/2013");
            Tache tache1 = tacheRepository.save(new Tache("Analyse", tacheDebut1, tacheFin1, 1500.0, projet1));

            Date tacheDebut2 = sdf.parse("10/03/2013");
            Date tacheFin2 = sdf.parse("15/03/2013");
            Tache tache2 = tacheRepository.save(new Tache("Conception", tacheDebut2, tacheFin2, 1200.0, projet1));

            Date tacheDebut3 = sdf.parse("10/04/2013");
            Date tacheFin3 = sdf.parse("25/04/2013");
            Tache tache3 = tacheRepository.save(new Tache("Développement", tacheDebut3, tacheFin3, 2000.0, projet1));

            // Affectations
            Date realDebut1 = sdf.parse("10/02/2013");
            Date realFin1 = sdf.parse("20/02/2013");
            employeTacheRepository.save(new EmployeTache(realDebut1, realFin1, emp1, tache1));

            Date realDebut2 = sdf.parse("10/03/2013");
            Date realFin2 = sdf.parse("15/03/2013");
            employeTacheRepository.save(new EmployeTache(realDebut2, realFin2, emp1, tache2));

            Date realDebut3 = sdf.parse("10/04/2013");
            Date realFin3 = sdf.parse("25/04/2013");
            employeTacheRepository.save(new EmployeTache(realDebut3, realFin3, emp1, tache3));

            return "✅ Données créées !";
        } catch (Exception e) {
            return "❌ Erreur : " + e.getMessage();
        }
    }

    @GetMapping("/test/taches-employe")
    public List<Tache> testTachesEmploye() {
        return employeService.getTachesRealiseesByEmploye(1);
    }

    @GetMapping("/test/projets-employe")
    public List<Projet> testProjetsEmploye() {
        return employeService.getProjetsGeresByEmploye(1);
    }

    @GetMapping("/test/taches-projet")
    public List<Tache> testTachesProjet() {
        return projetService.getTachesRealiseesByProjet(1);
    }

    @GetMapping("/test/taches-chers")
    public List<Tache> testTachesChers() {
        return tacheService.getTachesPrixSuperieurA1000();
    }
}

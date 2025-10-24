package ma.projet.etatcivil.controller;

import ma.projet.etatcivil.entity.*;
import ma.projet.etatcivil.repository.*;
import ma.projet.etatcivil.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RestController
public class TestController {

    @Autowired
    private HommeRepository hommeRepository;
    @Autowired
    private FemmeRepository femmeRepository;
    @Autowired
    private MariageRepository mariageRepository;

    @Autowired
    private HommeService hommeService;
    @Autowired
    private FemmeService femmeService;

    @GetMapping("/init")
    public String initDonnees() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            // Créer 5 hommes
            Homme h1 = hommeRepository.save(new Homme("SAFI", "SAID", "0612345678", "Rabat", sdf.parse("01/01/1970")));
            Homme h2 = hommeRepository.save(new Homme("ALI", "MOHAMMED", "0687654321", "Casablanca", sdf.parse("02/02/1975")));
            Homme h3 = hommeRepository.save(new Homme("KARIM", "OMAR", "0611223344", "Marrakech", sdf.parse("03/03/1980")));
            Homme h4 = hommeRepository.save(new Homme("YASSINE", "ADIL", "0655667788", "Fès", sdf.parse("04/04/1985")));
            Homme h5 = hommeRepository.save(new Homme("TARIQ", "AMINE", "0699887766", "Tanger", sdf.parse("05/05/1990")));

            // Créer 10 femmes
            Femme f1 = femmeRepository.save(new Femme("SALIMA", "RAMI", "0611111111", "Rabat", sdf.parse("01/01/1972")));
            Femme f2 = femmeRepository.save(new Femme("AMAL", "ALI", "0622222222", "Casablanca", sdf.parse("02/02/1977")));
            Femme f3 = femmeRepository.save(new Femme("WAFA", "ALAOUI", "0633333333", "Marrakech", sdf.parse("03/03/1982")));
            Femme f4 = femmeRepository.save(new Femme("KARIMA", "ALAMI", "0644444444", "Fès", sdf.parse("04/04/1987")));
            Femme f5 = femmeRepository.save(new Femme("LAILA", "BENZ", "0655555555", "Tanger", sdf.parse("05/05/1992")));
            Femme f6 = femmeRepository.save(new Femme("NOURA", "EL KADIR", "0666666666", "Rabat", sdf.parse("06/06/1973")));
            Femme f7 = femmeRepository.save(new Femme("SOUMIA", "HASSAN", "0677777777", "Casablanca", sdf.parse("07/07/1978")));
            Femme f8 = femmeRepository.save(new Femme("ZINEB", "CHAFI", "0688888888", "Marrakech", sdf.parse("08/08/1983")));
            Femme f9 = femmeRepository.save(new Femme("HIBA", "MEKKI", "0699999999", "Fès", sdf.parse("09/09/1988")));
            Femme f10 = femmeRepository.save(new Femme("MANAL", "BOUZID", "0600000000", "Tanger", sdf.parse("10/10/1993")));

            // Créer des mariages
            mariageRepository.save(new Mariage(sdf.parse("03/09/1990"), null, 4, h1, f1));
            mariageRepository.save(new Mariage(sdf.parse("03/09/1995"), null, 2, h1, f2));
            mariageRepository.save(new Mariage(sdf.parse("04/11/2000"), null, 3, h1, f3));
            mariageRepository.save(new Mariage(sdf.parse("03/09/1989"), sdf.parse("03/09/1990"), 0, h1, f4));

            mariageRepository.save(new Mariage(sdf.parse("01/01/2000"), null, 1, h2, f5));
            mariageRepository.save(new Mariage(sdf.parse("01/01/2005"), null, 2, h2, f6));

            mariageRepository.save(new Mariage(sdf.parse("01/01/2010"), null, 3, h3, f7));
            mariageRepository.save(new Mariage(sdf.parse("01/01/2015"), null, 4, h3, f8));

            mariageRepository.save(new Mariage(sdf.parse("01/01/2020"), null, 5, h4, f9));

            mariageRepository.save(new Mariage(sdf.parse("01/01/2021"), null, 6, h5, f10));

            return "✅ Données créées !";
        } catch (Exception e) {
            return "❌ Erreur : " + e.getMessage();
        }
    }

    @GetMapping("/test/femmes")
    public List<Femme> testFemmes() {
        return femmeRepository.findAll();
    }

    @GetMapping("/test/femme-plus-agee")
    public Femme testFemmePlusAgee() {
        return femmeRepository.findAll().stream()
                .min((f1, f2) -> f1.getDateNaissance().compareTo(f2.getDateNaissance()))
                .orElse(null);
    }

    @GetMapping("/test/epouses-homme")
    public List<Mariage> testEpousesHomme() {
        return hommeService.getEpousesByHommeAndDates(1, null, null);
    }

    @GetMapping("/test/enfants-femme")
    public Long testEnfantsFemme() {
        return femmeService.getNombreEnfantsEntreDeuxDates(1, null, null);
    }

    @GetMapping("/test/femmes-deux-mariages")
    public List<Femme> testFemmesDeuxMariages() {
        return femmeService.getFemmesMarieesPlusDeDeuxFois();
    }

    @GetMapping("/test/hommes-quatre-femmes")
    public List<Homme> testHommesQuatreFemmes() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date start = sdf.parse("01/01/1980");
            Date end = sdf.parse("01/01/2025");
            return hommeService.getHommesMariesAQuatreFemmesEntreDeuxDates(start, end);
        } catch (Exception e) {
            return null;
        }
    }

    @GetMapping("/test/mariages-homme/{id}")
    public String testMariagesHomme(@PathVariable Integer id) {
        return hommeService.afficherMariagesDunHomme(id);
    }
}

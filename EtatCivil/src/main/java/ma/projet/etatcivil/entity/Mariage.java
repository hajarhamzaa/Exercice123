package ma.projet.etatcivil.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "mariage")
@NamedNativeQueries({
        @NamedNativeQuery(
                name = "Mariage.countEnfantsByFemmeAndDates",
                query = "SELECT COUNT(*) FROM mariage WHERE femme_id = ?1 AND dateDebut BETWEEN ?2 AND ?3",
                resultClass = Long.class
        )
})
@NamedQueries({
        @NamedQuery(
                name = "Mariage.findFemmesMarieesPlusDeDeuxFois",
                query = "SELECT f FROM Femme f JOIN f.mariages m GROUP BY f HAVING COUNT(m) >= 2"
        )
})
public class Mariage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "date_debut", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date dateDebut;

    @Column(name = "date_fin")
    @Temporal(TemporalType.DATE)
    private Date dateFin;

    @Column(name = "nbr_enfant", nullable = false)
    private Integer nbrEnfant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "homme_id", nullable = false)
    private Homme homme;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "femme_id", nullable = false)
    private Femme femme;

    public Mariage() {}
    public Mariage(Date dateDebut, Date dateFin, Integer nbrEnfant, Homme homme, Femme femme) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nbrEnfant = nbrEnfant;
        this.homme = homme;
        this.femme = femme;
    }

    // Getters & Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Date getDateDebut() { return dateDebut; }
    public void setDateDebut(Date dateDebut) { this.dateDebut = dateDebut; }
    public Date getDateFin() { return dateFin; }
    public void setDateFin(Date dateFin) { this.dateFin = dateFin; }
    public Integer getNbrEnfant() { return nbrEnfant; }
    public void setNbrEnfant(Integer nbrEnfant) { this.nbrEnfant = nbrEnfant; }
    public Homme getHomme() { return homme; }
    public void setHomme(Homme homme) { this.homme = homme; }
    public Femme getFemme() { return femme; }
    public void setFemme(Femme femme) { this.femme = femme; }
}
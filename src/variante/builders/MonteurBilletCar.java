package variante.builders;

import java.util.Map;
import variante.abstractions.MonteurBillet;
import variante.modeles.BilletCar;
import variante.modeles.BilletCarFabrique;
import variante.modeles.ClasseVoyage;

/** Monteur concret : valide les étapes et calcule le prix à la construction. */
public class MonteurBilletCar implements MonteurBillet {
    public static final int BAGAGES_GRATUITS = 1;
    public static final int BAGAGES_MAX = 3;
    public static final long PRIX_BAGAGE_SUPPLEMENTAIRE = 1_000L;
    public static final long PRIX_ASSURANCE = 500L;

    // Tarifs pédagogiques (XAF), non officiels.
    private static final Map<String, Long> TARIFS = Map.of(
            "Yaoundé-Douala", 5_000L,
            "Yaoundé-Bafoussam", 6_000L,
            "Yaoundé-Bertoua", 7_000L,
            "Douala-Bafoussam", 4_000L);

    private String passager;
    private String depart;
    private String arrivee;
    private ClasseVoyage classe = ClasseVoyage.STANDARD;
    private int bagages = BAGAGES_GRATUITS;
    private boolean assurance = false;

    @Override
    public MonteurBillet passager(String nom) {
        this.passager = nom;
        return this;
    }

    @Override
    public MonteurBillet trajet(String depart, String arrivee) {
        this.depart = depart;
        this.arrivee = arrivee;
        return this;
    }

    @Override
    public MonteurBillet classe(ClasseVoyage classe) {
        this.classe = classe;
        return this;
    }

    @Override
    public MonteurBillet bagages(int nombre) {
        this.bagages = nombre;
        return this;
    }

    @Override
    public MonteurBillet avecAssurance(boolean assurance) {
        this.assurance = assurance;
        return this;
    }

    @Override
    public BilletCar construire() {
        if (passager == null || passager.isBlank()) {
            throw new IllegalStateException("Le nom du passager est obligatoire");
        }
        if (depart == null || arrivee == null) {
            throw new IllegalStateException("Le trajet est obligatoire");
        }
        if (depart.equals(arrivee)) {
            throw new IllegalStateException("Départ et arrivée doivent être différents");
        }
        if (bagages < 0 || bagages > BAGAGES_MAX) {
            throw new IllegalStateException("Nombre de bagages invalide : " + bagages);
        }
        Long base = tarif(depart, arrivee);
        if (base == null) {
            throw new IllegalStateException("Trajet non desservi : " + depart + " -> " + arrivee);
        }
        long prix = Math.round(base * classe.getCoefficient())
                + Math.max(0, bagages - BAGAGES_GRATUITS) * PRIX_BAGAGE_SUPPLEMENTAIRE
                + (assurance ? PRIX_ASSURANCE : 0L);
        return BilletCarFabrique.creer(passager, depart, arrivee, classe, bagages, assurance, prix);
    }

    private static Long tarif(String a, String b) {
        Long t = TARIFS.get(a + "-" + b);
        return t != null ? t : TARIFS.get(b + "-" + a);
    }
}

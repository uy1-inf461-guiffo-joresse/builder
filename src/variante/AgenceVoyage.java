package variante;

import variante.abstractions.MonteurBillet;
import variante.builders.MonteurBilletCar;
import variante.modeles.BilletCar;
import variante.modeles.ClasseVoyage;

/** Directeur : fournit des formules prédéfinies en pilotant un monteur. */
public class AgenceVoyage {
    public BilletCar billetEconomique(String passager, String depart, String arrivee) {
        MonteurBillet monteur = new MonteurBilletCar();
        return monteur.passager(passager).trajet(depart, arrivee)
                .classe(ClasseVoyage.STANDARD).bagages(1).avecAssurance(false)
                .construire();
    }

    public BilletCar billetVip(String passager, String depart, String arrivee) {
        MonteurBillet monteur = new MonteurBilletCar();
        return monteur.passager(passager).trajet(depart, arrivee)
                .classe(ClasseVoyage.VIP).bagages(2).avecAssurance(true)
                .construire();
    }
}

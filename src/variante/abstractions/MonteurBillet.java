package variante.abstractions;

import variante.modeles.BilletCar;
import variante.modeles.ClasseVoyage;

/** Monteur abstrait : étapes de construction chaînables, puis construire(). */
public interface MonteurBillet {
    MonteurBillet passager(String nom);

    MonteurBillet trajet(String depart, String arrivee);

    MonteurBillet classe(ClasseVoyage classe);

    MonteurBillet bagages(int nombre);

    MonteurBillet avecAssurance(boolean assurance);

    BilletCar construire();
}

package variante.modeles;

/** Passerelle permettant aux monteurs (autre package) de créer un BilletCar. */
public final class BilletCarFabrique {
    private BilletCarFabrique() {
    }

    public static BilletCar creer(String passager, String depart, String arrivee,
                                  ClasseVoyage classe, int bagages, boolean assurance, long prix) {
        return new BilletCar(passager, depart, arrivee, classe, bagages, assurance, prix);
    }
}

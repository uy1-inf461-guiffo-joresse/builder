package variante.modeles;

/**
 * Produit : billet de car immuable. Il ne peut être créé que par un monteur
 * (constructeur à visibilité package), donc jamais dans un état incomplet.
 */
public final class BilletCar {
    private final String passager;
    private final String depart;
    private final String arrivee;
    private final ClasseVoyage classe;
    private final int bagages;
    private final boolean assurance;
    private final long prix;

    BilletCar(String passager, String depart, String arrivee, ClasseVoyage classe,
              int bagages, boolean assurance, long prix) {
        this.passager = passager;
        this.depart = depart;
        this.arrivee = arrivee;
        this.classe = classe;
        this.bagages = bagages;
        this.assurance = assurance;
        this.prix = prix;
    }

    public String getPassager() { return passager; }
    public String getDepart() { return depart; }
    public String getArrivee() { return arrivee; }
    public ClasseVoyage getClasse() { return classe; }
    public int getBagages() { return bagages; }
    public boolean isAssurance() { return assurance; }
    public long getPrix() { return prix; }

    public void afficher() {
        System.out.println("Passager  : " + passager);
        System.out.println("Trajet    : " + depart + " -> " + arrivee);
        System.out.println("Classe    : " + classe);
        System.out.println("Bagages   : " + bagages);
        System.out.println("Assurance : " + (assurance ? "oui" : "non"));
        System.out.println("Prix      : " + prix + " XAF");
    }
}

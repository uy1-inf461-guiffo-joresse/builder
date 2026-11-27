package variante;

import variante.builders.MonteurBilletCar;
import variante.modeles.ClasseVoyage;

public class Client {
    public static void main(String[] args) {
        AgenceVoyage agence = new AgenceVoyage();

        System.out.println("=== Formule économique (directeur) ===");
        agence.billetEconomique("Mballa Jean", "Yaoundé", "Douala").afficher();

        System.out.println("\n=== Formule VIP (directeur) ===");
        agence.billetVip("Nkeng Aïcha", "Yaoundé", "Bafoussam").afficher();

        System.out.println("\n=== Billet personnalisé (monteur utilisé directement) ===");
        new MonteurBilletCar()
                .passager("Tchamba Paul")
                .trajet("Douala", "Bafoussam")
                .classe(ClasseVoyage.CONFORT)
                .bagages(3)
                .avecAssurance(true)
                .construire()
                .afficher();

        System.out.println("\n=== Billet invalide (validation) ===");
        try {
            new MonteurBilletCar().passager("Test").trajet("Douala", "Douala").construire();
        } catch (IllegalStateException e) {
            System.out.println("Refusé : " + e.getMessage());
        }
    }
}

package tests;

import cours.Directeur;
import cours.modeles.Pizza;
import variante.AgenceVoyage;
import variante.builders.MonteurBilletCar;
import variante.modeles.BilletCar;
import variante.modeles.ClasseVoyage;

public class ValidationBuilderTest {
    public static void main(String[] args) {
        verifierCours();
        verifierVariante();
        verifierValidation();
        System.out.println("Tous les tests du patron Builder ont réussi.");
    }

    private static void verifierCours() {
        Directeur d = new Directeur();
        Pizza reine = d.construirePizzaReine();
        assert "croisée".equals(reine.getPate()) : "pâte reine";
        assert "douce".equals(reine.getSauce()) : "sauce reine";
        assert "jambon+champignon".equals(reine.getGarniture()) : "garniture reine";
        Pizza piquante = d.construirePizzaPiquante();
        assert "feuilletée".equals(piquante.getPate()) : "pâte piquante";
        assert "piquante".equals(piquante.getSauce()) : "sauce piquante";
        assert "pepperoni+salami".equals(piquante.getGarniture()) : "garniture piquante";
        assert reine != piquante : "deux produits distincts";
    }

    private static void verifierVariante() {
        AgenceVoyage agence = new AgenceVoyage();
        BilletCar eco = agence.billetEconomique("A", "Yaoundé", "Douala");
        assert eco.getPrix() == 5_000L : "prix éco : " + eco.getPrix();
        BilletCar vip = agence.billetVip("B", "Yaoundé", "Bafoussam");
        // 6000*2 + 1 bagage supplémentaire (1000) + assurance (500)
        assert vip.getPrix() == 13_500L : "prix VIP : " + vip.getPrix();
        BilletCar perso = new MonteurBilletCar().passager("C").trajet("Bafoussam", "Douala")
                .classe(ClasseVoyage.CONFORT).bagages(3).avecAssurance(true).construire();
        // trajet inversé reconnu : 4000*1.5 + 2*1000 + 500
        assert perso.getPrix() == 8_500L : "prix perso : " + perso.getPrix();
    }

    private static void verifierValidation() {
        refuse(new MonteurBilletCar().trajet("Yaoundé", "Douala"), "passager manquant");
        refuse(new MonteurBilletCar().passager("D"), "trajet manquant");
        refuse(new MonteurBilletCar().passager("D").trajet("Douala", "Douala"), "même ville");
        refuse(new MonteurBilletCar().passager("D").trajet("Yaoundé", "Kribi"), "trajet inconnu");
        refuse(new MonteurBilletCar().passager("D").trajet("Yaoundé", "Douala").bagages(4),
                "trop de bagages");
    }

    private static void refuse(variante.abstractions.MonteurBillet m, String cas) {
        try {
            m.construire();
            assert false : "aurait dû être refusé : " + cas;
        } catch (IllegalStateException attendu) {
            // comportement attendu
        }
    }
}

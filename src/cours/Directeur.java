package cours;

import cours.abstractions.MonteurPizza;
import cours.builders.MonteurPizzaPiquante;
import cours.builders.MonteurPizzaReine;
import cours.modeles.Pizza;

public class Directeur {
    public Pizza construirePizzaReine() {
        MonteurPizza monteur = new MonteurPizzaReine();
        return monteur.getPizza();
    }

    public Pizza construirePizzaPiquante() {
        MonteurPizza monteur = new MonteurPizzaPiquante();
        return monteur.getPizza();
    }
}

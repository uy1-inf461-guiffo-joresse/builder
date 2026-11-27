package variante.modeles;

public enum ClasseVoyage {
    STANDARD(1.0),
    CONFORT(1.5),
    VIP(2.0);

    private final double coefficient;

    ClasseVoyage(double coefficient) {
        this.coefficient = coefficient;
    }

    public double getCoefficient() {
        return coefficient;
    }
}

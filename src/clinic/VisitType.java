package clinic;

public enum VisitType {

    CHECK_UP("Check-up", 20.0),
    VACCINATION("Vaccination", 30.0),
    TREATMENT("Treatment", 45.0);

    private final String label;
    private final double basePrice;

    VisitType(String label, double basePrice) {
        this.label = label;
        this.basePrice = basePrice;
    }

    public String getLabel() {
        return label;
    }

    public double getBasePrice() {
        return basePrice;
    }
}

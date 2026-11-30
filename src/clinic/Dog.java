package clinic;

public class Dog extends Pet {

    private double weight;

    public Dog(String petId, String name, double weight) {
        super(petId, name);
        setWeight(weight);
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be positive: " + weight);
        }
        this.weight = weight;
    }

    @Override
    public String getSpecies() {
        return "Dog";
    }

    @Override
    public int getCheckUpInterval() {
        return 12;
    }

    @Override
    public double priceFor(VisitType type) {
        if (type == null) {
            throw new IllegalArgumentException("Visit type cannot be null.");
        }
        double price = type.getBasePrice();
        if (weight > 20.0) {
            price += 10.0;
        }
        return price;
    }
}

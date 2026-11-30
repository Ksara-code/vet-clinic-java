package clinic;

public class Rabbit extends Pet {

    private boolean needsDentalCheck;

    public Rabbit(String petId, String name, boolean needsDentalCheck) {
        super(petId, name);
        this.needsDentalCheck = needsDentalCheck;
    }

    public boolean needsDentalCheck() {
        return needsDentalCheck;
    }

    public void setNeedsDentalCheck(boolean needsDentalCheck) {
        this.needsDentalCheck = needsDentalCheck;
    }

    @Override
    public String getSpecies() {
        return "Rabbit";
    }

    @Override
    public int getCheckUpInterval() {
        return 6;
    }

    @Override
    public double priceFor(VisitType type) {
        if (type == null) {
            throw new IllegalArgumentException("Visit type cannot be null.");
        }
        double price = type.getBasePrice();
        if (needsDentalCheck) {
            price += 8.0;
        }
        return price;
    }
}

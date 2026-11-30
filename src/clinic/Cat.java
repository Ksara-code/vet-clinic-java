package clinic;

	public class Cat extends Pet {

	    private boolean indoor;

	    public Cat(String petId, String name, boolean indoor) {
	        super(petId, name);
	        this.indoor = indoor;
	    }

	    public boolean isIndoor() {
	        return indoor;
	    }

	    public void setIndoor(boolean indoor) {
	        this.indoor = indoor;
	    }

	    @Override
	    public String getSpecies() {
	        return "Cat";
	    }

	    @Override
	    public int getCheckUpInterval() {
	        if (indoor) {
	            return 12;
	        }
	        return 6;
	    }

	    @Override
	    public double priceFor(VisitType type) {
	        if (type == null) {
	            throw new IllegalArgumentException("Visit type cannot be null.");
	        }
	        double price = type.getBasePrice();
	        if (!indoor) {
	            price += 5.0;
	        }
	        return price;
	    }


}

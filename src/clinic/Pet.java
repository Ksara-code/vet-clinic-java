package clinic;


	import java.util.ArrayList;
	import java.util.List;
	import java.util.Objects;

	public abstract class Pet {

	    private final String petId;
	    private String name;
	    private final List<Visit> visits = new ArrayList<>();

	    public Pet(String petId, String name) {
	        if (petId == null || petId.isBlank()) {
	            throw new IllegalArgumentException("Pet ID cannot be empty.");
	        }
	        this.petId = petId.trim();
	        setName(name);
	    }

	    public String getPetId() {
	        return petId;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        if (name == null || name.isBlank()) {
	            throw new IllegalArgumentException("Pet name cannot be empty.");
	        }
	        this.name = name.trim();
	    }

	    public List<Visit> getVisits() {
	        return List.copyOf(visits);
	    }

	    public Visit recordVisit(VisitType type, int month) {
	        if (type == null) {
	            throw new IllegalArgumentException("Visit type cannot be null.");
	        }
	        double price = priceFor(type);
	        Visit visit = new Visit(type, month, price);
	        visits.add(visit);
	        return visit;
	    }

	    public double totalCost() {
	        double total = 0.0;
	        for (Visit visit : visits) {
	            total += visit.getPrice();
	        }
	        return total;
	    }

	    public boolean isDueForCheckUp(int currentMonth) {
	        if (currentMonth < 1) {
	            throw new IllegalArgumentException("Current month must be at least 1: " + currentMonth);
	        }
	        int lastCheckUpMonth = -1;
	        for (Visit visit : visits) {
	            if (visit.getType() == VisitType.CHECK_UP && visit.getMonth() > lastCheckUpMonth) {
	                lastCheckUpMonth = visit.getMonth();
	            }
	        }
	        if (lastCheckUpMonth == -1) {
	            return true;
	        }
	        return (currentMonth - lastCheckUpMonth) >= getCheckUpInterval();
	    }

	    public abstract String getSpecies();

	    public abstract int getCheckUpInterval();

	    public abstract double priceFor(VisitType type);

	    @Override
	    public boolean equals(Object other) {
	        if (this == other) {
	            return true;
	        }
	        if (!(other instanceof Pet)) {
	            return false;
	        }
	        Pet that = (Pet) other;
	        return petId.equals(that.petId);
	    }

	    @Override
	    public int hashCode() {
	        return Objects.hash(petId);
	    }

	    @Override
	    public String toString() {
	        return getSpecies() + "[id=" + petId + ", name=" + name + "]";
	    }


}

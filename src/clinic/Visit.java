package clinic;

public class Visit {


	    private final VisitType type;
	    private final int month;
	    private final double price;

	    public Visit(VisitType type, int month, double price) {
	        if (type == null) {
	            throw new IllegalArgumentException("Visit type cannot be null.");
	        }
	        if (month < 1) {
	            throw new IllegalArgumentException("Month must be at least 1: " + month);
	        }
	        if (price < 0) {
	            throw new IllegalArgumentException("Price cannot be negative: " + price);
	        }
	        this.type = type;
	        this.month = month;
	        this.price = price;
	    }

	    public VisitType getType() {
	        return type;
	    }

	    public int getMonth() {
	        return month;
	    }

	    public double getPrice() {
	        return price;
	    }

	    @Override
	    public String toString() {
	        return "Visit[type=" + type + ", month=" + month + ", price=" + price + "]";
	    }


}

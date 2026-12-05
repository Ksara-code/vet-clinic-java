package clinic;



import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Owner {

    private final String name;
    private String phone;
    private String email;
    private final List<Pet> pets = new ArrayList<>();

    public Owner(String name, String phone, String email) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Owner name cannot be empty.");
        }

        this.name = name.trim();
        this.phone = phone;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void addPet(Pet pet) {

        if (pet == null) {
            throw new IllegalArgumentException(
                    "Pet cannot be null.");
        }

        if (pets.contains(pet)) {
            throw new IllegalArgumentException(
                    "Pet already registered.");
        }

        pets.add(pet);
    }

    public List<Pet> getPets() {
        return List.copyOf(pets);
    }

    public int getNumberOfPets() {
        return pets.size();
    }

    public double getTotalBill() {

        double total = 0.0;

        for (Pet pet : pets) {
            total += pet.totalCost();
        }

        return total;
    }

    @Override
    public boolean equals(Object other) {

        if (this == other) {
            return true;
        }

        if (!(other instanceof Owner)) {
            return false;
        }

        Owner that = (Owner) other;

        return name.equalsIgnoreCase(that.name)
                && Objects.equals(email, that.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                name.toLowerCase(),
                email);
    }

    @Override
    public String toString() {

        return "Owner[name="
                + name
                + ", pets="
                + pets.size()
                + "]";
    }
}
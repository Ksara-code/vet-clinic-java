package clinic;

import java.util.ArrayList;
import java.util.List;

public class Owner {

    private final String name;
    private String phone;
    private String email;
    private final List<Pet> pets = new ArrayList<>();

    public Owner(String name, String phone, String email) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Owner name cannot be empty.");
        }
        this.name = name;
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
            throw new IllegalArgumentException("Pet cannot be null.");
        }
        pets.add(pet);
    }

    public List<Pet> getPets() {
        return List.copyOf(pets);
    }

    public double getTotalBill() {
        double total = 0;
        for (Pet pet : pets) {
            for (Visit visit : pet.getVisits()) {
                total += visit.getPrice();
            }
        }
        return total;
    }

    @Override
    public String toString() {
        return name + " (" + phone + ", " + email + ") - " + pets.size() + " pet(s)";
    }
}
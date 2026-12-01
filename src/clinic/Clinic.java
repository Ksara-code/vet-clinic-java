package clinic;

import java.util.ArrayList;
import java.util.List;

public class Clinic {

    private final List<Owner> owners = new ArrayList<>();
    private int currentMonth;

    public Clinic(int currentMonth) {
        setCurrentMonth(currentMonth);
    }

    public int getCurrentMonth() {
        return currentMonth;
    }

    public void setCurrentMonth(int currentMonth) {
        if (currentMonth < 1) {
            throw new IllegalArgumentException("Month must be 1 or higher: " + currentMonth);
        }
        this.currentMonth = currentMonth;
    }

    public Owner registerOwner(String name, String phone, String email) {
        Owner owner = new Owner(name, phone, email);
        owners.add(owner);
        return owner;
    }

    public void registerPet(Owner owner, Pet pet) {
        if (owner == null || !owners.contains(owner)) {
            throw new IllegalArgumentException("Owner is not registered in this clinic.");
        }
        owner.addPet(pet);
    }

    public Visit recordVisit(Pet pet, VisitType type) {
        if (pet == null) {
            throw new IllegalArgumentException("Pet cannot be null.");
        }
        return pet.recordVisit(type, currentMonth);
    }

    public List<Pet> getPetsDueForCheckUp() {
        List<Pet> due = new ArrayList<>();
        for (Owner owner : owners) {
            for (Pet pet : owner.getPets()) {
                if (pet.isDueForCheckUp(currentMonth)) {
                    due.add(pet);
                }
            }
        }
        return due;
    }

    public Owner findOwnerByName(String name) {
        if (name == null) {
            return null;
        }
        for (Owner owner : owners) {
            if (owner.getName().equalsIgnoreCase(name.trim())) {
                return owner;
            }
        }
        return null;
    }

    public List<Owner> getOwners() {
        return List.copyOf(owners);
    }
}
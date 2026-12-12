package clinic;

import java.util.Scanner;

public class ClinicConsole {

    private final Clinic clinic;
    private final Scanner scanner;

    public ClinicConsole(Clinic clinic) {
        this.clinic = clinic;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        System.out.println("===== VET CLINIC =====");
        System.out.println("1. Register an owner");
        System.out.println("2. Register a pet to an owner");
        System.out.println("3. Record a visit for a pet");
        System.out.println("4. List all pets due for a check-up");
        System.out.println("5. Show owner's visit history and total bill");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }
    private void registerOwner() {
        System.out.print("Enter owner name: ");
        String name = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        clinic.registerOwner(name, phone, email);

        System.out.println("Owner registered successfully!");
    }
    public void run() {
        while (true) {
            showMenu();

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    registerOwner();
                    break;
                    
                case "2":
                    registerPet();
                    break;
                    
                case "3":
                    recordVisit();
                    break;
                    
                case "4":
                    listDuePets();
                    break;
                    
                case "5":
                    showOwnerHistory();
                    break;

                case "0":
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid or unavailable option.");
            }
        }
    }
        private void registerPet() {
            System.out.print("Enter owner name: ");
            String ownerName = scanner.nextLine();

            Owner owner = clinic.findOwnerByName(ownerName);

            if (owner == null) {
                System.out.println("Owner not found.");
                return;
            }

            System.out.print("Enter pet ID: ");
            String petId = scanner.nextLine();

            System.out.print("Enter pet name: ");
            String name = scanner.nextLine();

            System.out.println("1. Dog");
            System.out.println("2. Cat");
            System.out.println("3. Rabbit");
            System.out.print("Choose pet type: ");

            String type = scanner.nextLine();

            Pet pet;

            switch (type) {
                case "1":
                    System.out.print("Enter weight (kg): ");
                    double weight;
                    try {
                        weight = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Enter a positive number for the dog's weight.");
                        return;
                    }
                    if (!Double.isFinite(weight) || weight <= 0) {
                        System.out.println("Enter a positive number for the dog's weight.");
                        return;
                    }
                    pet = new Dog(petId, name, weight);
                    break;

                case "2":
                    System.out.print("Indoor cat? (yes/no): ");
                    boolean indoor = scanner.nextLine().equalsIgnoreCase("yes");
                    pet = new Cat(petId, name, indoor);
                    break;

                case "3":
                    System.out.print("Needs dental check? (yes/no): ");
                    boolean dental = scanner.nextLine().equalsIgnoreCase("yes");
                    pet = new Rabbit(petId, name, dental);
                    break;

                default:
                    System.out.println("Invalid pet type.");
                    return;
            }

            clinic.registerPet(owner, pet);

            System.out.println("Pet registered successfully!");
        }
       
        private void recordVisit() {
            System.out.print("Enter owner name: ");
            String ownerName = scanner.nextLine();

            Owner owner = clinic.findOwnerByName(ownerName);

            if (owner == null) {
                System.out.println("Owner not found.");
                return;
            }
            System.out.print("Enter pet ID: ");
            String petId = scanner.nextLine();

            Pet selectedPet = null;

            for (Pet pet : owner.getPets()) {
                if (pet.getPetId().equalsIgnoreCase(petId)) {
                    selectedPet = pet;
                    break;
                }
            }

            if (selectedPet == null) {
                System.out.println("Pet not found.");
                return;
            }

            System.out.println("1. Check-up");
            System.out.println("2. Vaccination");
            System.out.println("3. Treatment");
            System.out.print("Choose visit type: ");

            String choice = scanner.nextLine();

            VisitType type;

            switch (choice) {
                case "1":
                    type = VisitType.CHECK_UP;
                    break;

                case "2":
                    type = VisitType.VACCINATION;
                    break;

                case "3":
                    type = VisitType.TREATMENT;
                    break;

                default:
                    System.out.println("Invalid visit type.");
                    return;
            }

            Visit visit = clinic.recordVisit(selectedPet, type);

            System.out.println("Visit recorded successfully!");
            System.out.println("Visit price: " + visit.getPrice());
        }
        private void listDuePets() {
            System.out.println("Pets due for a check-up:");

            if (clinic.getPetsDueForCheckUp().isEmpty()) {
                System.out.println("No pets are due for a check-up.");
                return;
            }

            for (Pet pet : clinic.getPetsDueForCheckUp()) {
                System.out.println(pet);
            }
        }
        private void showOwnerHistory() {
            System.out.print("Enter owner name: ");
            String ownerName = scanner.nextLine();

            Owner owner = clinic.findOwnerByName(ownerName);

            if (owner == null) {
                System.out.println("Owner not found.");
                return;
            }

            System.out.println("Owner: " + owner.getName());

            for (Pet pet : owner.getPets()) {
                System.out.println("Pet: " + pet.getName());

                for (Visit visit : pet.getVisits()) {
                    System.out.println("Visit type: " + visit.getType());
                    System.out.println("Month: " + visit.getMonth());
                    System.out.println("Price: " + visit.getPrice());
                }
            }

            System.out.println("Total bill: " + owner.getTotalBill());
        }
    }

    

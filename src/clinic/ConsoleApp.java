package clinic;

public class ConsoleApp {

    public static void main(String[] args) {

        Clinic clinic = new Clinic(1);

        // Sample data
        Owner owner1 = clinic.registerOwner(
            "Ana", "0691234567", "ana@example.com"
        );

        Owner owner2 = clinic.registerOwner(
            "Sara", "0681234567", "sara@example.com"
        );

        Pet dog = new Dog("P001", "Max", 15);
        Pet cat = new Cat("P002", "Luna", true);
        Pet rabbit = new Rabbit("P003", "Bunny", true);

        clinic.registerPet(owner1, dog);
        clinic.registerPet(owner1, cat);
        clinic.registerPet(owner2, rabbit);

        clinic.recordVisit(dog, VisitType.CHECK_UP);
        clinic.recordVisit(cat, VisitType.VACCINATION);

        ClinicConsole console = new ClinicConsole(clinic);

        console.run();
    }
}

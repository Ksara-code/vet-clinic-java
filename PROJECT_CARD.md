# Project card

## Team

Team name: Vet Clinic

| Name | GitHub username |
|------|-----------------|
| Ksara Metkaj | Ksara-code |
| Espavela Mirce | Espavelmirce |
| Klotilda Nikolli | nikolliklotilda111 |

Repository: https://github.com/Ksara-code/vet-clinic-java

## The idea

What the program does, in two sentences:
A veterinary clinic keeps track of pet owners, their pets, and every visit they make to the clinic. Each pet species works out its own check-up interval and visit price, allowing the clinic to see overdue check-ups and calculate any owner's total bill.

Who uses it, and what they want to get done:
Veterinary receptionists and staff use it to register clients and pets, record visits, check which pets are due for a routine check-up, and total an owner's bill.

## Classes

| Class | What it is responsible for, in one sentence |
|-------|---------------------------------------------|
| Clinic | Keeps the registered owners and the current month, and coordinates registrations, visits, and check-up reports. |
| Owner | Keeps an owner's contact details and owns their list of pets, calculating the owner's total bill. |
| Pet | Abstract parent that keeps a pet's identity and visit history, and checks whether its next check-up is due. |
| Dog | Works out a dog's twelve-month check-up interval and visit price, adding a surcharge for dogs heavier than 20 kg. |
| Cat | Works out a cat's check-up interval and visit price based on whether the cat lives indoors or outdoors. |
| Rabbit | Works out a rabbit's six-month check-up interval and visit price, adding a fee when a dental check is required. |
| Visit | Records a single clinic visit with its type, the month it took place, and the final price charged. |

## Relationships

- Hierarchy: abstract class Pet with subclasses Dog, Cat and Rabbit.
  The methods each subclass does differently: priceFor(VisitType) and getCheckUpInterval().
- Owns a list: Owner holds a list of Pet objects (Pet also holds a list of Visit objects, and Clinic holds a list of Owner objects) and each is the only class that changes its own list.
- Enum: VisitType with the constants CHECK_UP, VACCINATION and TREATMENT, each carrying a label and a base price.

## Menu

1. Register an owner
2. Register a pet to an owner
3. Record a visit for a pet
4. List all pets due for a check-up
5. Show an owner's visit history and total bill

## Sprint 2

Visits will use real LocalDate dates instead of month numbers, clinic data will be saved to a file, check-up and pricing rules will be tested with unit tests, and staff will view the day's appointments in a window.

## Who builds what first

| Member | The part they build first |
|--------|---------------------------|
| Espavela Mirce (Espavelmirce) | Pet and its three subclasses (Dog, Cat, Rabbit), Visit and VisitType |
| Ksara Metkaj (Ksara-code) | Clinic and Owner |
| Klotilda Nikolli ('nikolliklotilda111') | ClinicConsole menu and ConsoleApp sample data |


## Class Diagram

```mermaid
classDiagram
    direction TB

    class ConsoleApp {
        +main(String[] args)$ void
        -seedData()$ Clinic
    }

    class ClinicConsole {
        -Clinic clinic
        -Scanner input
        +ClinicConsole(Clinic clinic)
        +run() void
        -registerOwner() void
        -registerPet() void
        -recordVisit() void
        -listOverduePets() void
        -showOwnerReport() void
    }

    class Clinic {
        -List~Owner~ owners
        -int currentMonth
        +Clinic(int currentMonth)
        +getCurrentMonth() int
        +setCurrentMonth(int month) void
        +getOwners() List~Owner~
        +registerOwner(Owner owner) void
        +findOwner(String ownerId) Owner
        +getPetsDueForCheckUp() List~Pet~
    }

    class Owner {
        -String ownerId
        -String fullName
        -String phone
        -List~Pet~ pets
        +Owner(String ownerId, String fullName, String phone)
        +getOwnerId() String
        +getFullName() String
        +getPhone() String
        +getPets() List~Pet~
        +registerPet(Pet pet) void
        +findPet(String petId) Pet
        +totalBill() double
    }

    class Pet {
        <<abstract>>
        -String petId
        -String name
        -List~Visit~ visits
        +Pet(String petId, String name)
        +getPetId() String
        +getName() String
        +setName(String name) void
        +getVisits() List~Visit~
        +recordVisit(VisitType type, int month) Visit
        +totalCost() double
        +isDueForCheckUp(int currentMonth) boolean
        +getSpecies()* String
        +getCheckUpInterval()* int
        +priceFor(VisitType type)* double
    }

    class Dog {
        -double weight
        +Dog(String petId, String name, double weight)
        +getWeight() double
        +setWeight(double weight) void
        +getSpecies() String
        +getCheckUpInterval() int
        +priceFor(VisitType type) double
    }

    class Cat {
        -boolean indoor
        +Cat(String petId, String name, boolean indoor)
        +isIndoor() boolean
        +setIndoor(boolean indoor) void
        +getSpecies() String
        +getCheckUpInterval() int
        +priceFor(VisitType type) double
    }

    class Rabbit {
        -boolean needsDentalCheck
        +Rabbit(String petId, String name, boolean needsDentalCheck)
        +needsDentalCheck() boolean
        +setNeedsDentalCheck(boolean needsDentalCheck) void
        +getSpecies() String
        +getCheckUpInterval() int
        +priceFor(VisitType type) double
    }

    class Visit {
        -VisitType type
        -int month
        -double price
        +Visit(VisitType type, int month, double price)
        +getType() VisitType
        +getMonth() int
        +getPrice() double
    }

    class VisitType {
        <<enumeration>>
        CHECK_UP
        VACCINATION
        TREATMENT
        -String label
        -double basePrice
        +getLabel() String
        +getBasePrice() double
    }

    ConsoleApp ..> Clinic : creates and seeds
    ConsoleApp ..> ClinicConsole : starts
    ClinicConsole --> Clinic : coordinates with
    Clinic "1" *-- "0..*" Owner : holds list of
    Owner "1" *-- "0..*" Pet : holds list of
    Pet "1" *-- "0..*" Visit : holds list of
    Visit --> VisitType : has
    Pet <|-- Dog : extends
    Pet <|-- Cat : extends
    Pet <|-- Rabbit : extends


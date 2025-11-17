package org.example;

public class RefusedBequestDemo {
    public static void main(String[] args) {
        System.out.println("=== CAR (Uses most methods) ===");
        Car car = new Car("Toyota", "Camry", 2024, "Sedan");
        car.displayInfo();
        car.startEngine();
        car.openDoor(1);
        car.turnOnAC();
        car.refuel(40);
        car.playStereo();

        System.out.println("\n=== MOTORCYCLE (Refuses many methods) ===");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", "Street 750", 2024, "Cruiser");
        motorcycle.displayInfo();
        motorcycle.startEngine();
        // These don't make sense for motorcycle but are inherited:
        motorcycle.openDoor(1); // Fails - no doors!
        motorcycle.turnOnAC(); // Fails - no AC!
        motorcycle.activateWindshieldWipers(); // Fails - no windshield!

        System.out.println("\n=== BICYCLE (Refuses most methods) ===");
        Bicycle bicycle = new Bicycle("Trek", "Mountain X", 2024);
        bicycle.displayInfo();
        // These all fail or don't make sense:
        bicycle.startEngine(); // Fails - no engine!
        bicycle.refuel(5); // Fails - no fuel!
        bicycle.openDoor(1); // Fails - no doors!
        bicycle.turnOnAC(); // Fails - no AC!
        bicycle.changeOil(); // Fails - no engine!
        bicycle.playStereo(); // Fails - no stereo!

        System.out.println("\n=== ELECTRIC SCOOTER (Refuses many methods) ===");
        ElectricScooter scooter = new ElectricScooter("Xiaomi", "Mi Pro 2", 2024);
        scooter.displayInfo();
        scooter.chargeBattery(50);
        // These don't make sense:
        scooter.changeOil(); // Fails - electric!
        scooter.refuel(10); // Fails - uses battery!
        scooter.openDoor(1); // Fails - no doors!
        scooter.turnOnAC(); // Fails - no AC!

        System.out.println("\n=== THE PROBLEM ===");
        System.out.println("Each subclass inherits many methods it doesn't need or can't use!");
        System.out.println("This violates the Liskov Substitution Principle.");
        System.out.println("Better design: Use composition or interface segregation.");
    }
}

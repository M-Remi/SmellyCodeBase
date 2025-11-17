package org.example;


/**
 * Vehicle hierarchy demonstrating Refused Bequest code smell
 * Subclasses inherit methods they don't need or can't use properly
 */

// Base class with many methods that not all subclasses need
abstract class Vehicle {
    protected String make;
    protected String model;
    protected int year;
    protected String color;
    protected double price;
    protected String fuelType;
    protected int numberOfWheels;
    protected int numberOfDoors;
    protected int seatingCapacity;
    protected boolean hasEngine;
    protected double engineSize;
    protected String transmissionType;
    protected boolean hasWindshield;
    protected boolean hasSeatbelts;
    protected boolean hasAirConditioning;
    protected boolean hasStereo;
    protected boolean hasGPS;
    protected double currentSpeed;
    protected double maxSpeed;
    protected double fuelLevel;
    protected double fuelCapacity;

    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.currentSpeed = 0;
        this.fuelLevel = 0;
    }

    // Engine-related methods (not applicable to bicycles, electric scooters)
    public void startEngine() {
        if (hasEngine) {
            System.out.println(make + " " + model + " engine started");
        } else {
            System.out.println("This vehicle doesn't have an engine!");
        }
    }

    public void stopEngine() {
        if (hasEngine) {
            System.out.println(make + " " + model + " engine stopped");
        } else {
            System.out.println("This vehicle doesn't have an engine!");
        }
    }

    public void changeOil() {
        if (hasEngine && !fuelType.equals("Electric")) {
            System.out.println("Changing oil for " + make + " " + model);
        } else {
            System.out.println("This vehicle doesn't need oil changes!");
        }
    }

    public void checkEngineTemperature() {
        if (hasEngine) {
            System.out.println("Engine temperature: Normal");
        } else {
            System.out.println("No engine to check temperature!");
        }
    }

    // Fuel-related methods (not applicable to electric vehicles, bicycles)
    public void refuel(double amount) {
        if (fuelType.equals("Gasoline") || fuelType.equals("Diesel")) {
            fuelLevel = Math.min(fuelLevel + amount, fuelCapacity);
            System.out.println("Refueled. Current level: " + fuelLevel + " liters");
        } else {
            System.out.println("This vehicle doesn't use traditional fuel!");
        }
    }

    public double getFuelEfficiency() {
        if (fuelType.equals("Gasoline") || fuelType.equals("Diesel")) {
            return 15.5; // km per liter
        } else {
            System.out.println("This vehicle doesn't use traditional fuel!");
            return 0;
        }
    }

    public void checkFuelLevel() {
        if (fuelType.equals("Gasoline") || fuelType.equals("Diesel")) {
            System.out.println("Fuel level: " + fuelLevel + "/" + fuelCapacity + " liters");
        } else {
            System.out.println("This vehicle doesn't use traditional fuel!");
        }
    }

    // Door-related methods (not applicable to motorcycles, bicycles)
    public void openDoor(int doorNumber) {
        if (numberOfDoors > 0 && doorNumber <= numberOfDoors) {
            System.out.println("Door " + doorNumber + " opened");
        } else {
            System.out.println("This vehicle doesn't have doors!");
        }
    }

    public void closeDoor(int doorNumber) {
        if (numberOfDoors > 0 && doorNumber <= numberOfDoors) {
            System.out.println("Door " + doorNumber + " closed");
        } else {
            System.out.println("This vehicle doesn't have doors!");
        }
    }

    public void lockAllDoors() {
        if (numberOfDoors > 0) {
            System.out.println("All doors locked");
        } else {
            System.out.println("This vehicle doesn't have doors to lock!");
        }
    }

    // Climate control methods (not applicable to motorcycles, bicycles)
    public void turnOnAC() {
        if (hasAirConditioning) {
            System.out.println("Air conditioning turned on");
        } else {
            System.out.println("This vehicle doesn't have air conditioning!");
        }
    }

    public void setACTemperature(int temperature) {
        if (hasAirConditioning) {
            System.out.println("AC temperature set to " + temperature + "°C");
        } else {
            System.out.println("This vehicle doesn't have air conditioning!");
        }
    }

    // Transmission methods (not applicable to bicycles)
    public void shiftGear(int gear) {
        if (transmissionType != null) {
            System.out.println("Shifted to gear " + gear);
        } else {
            System.out.println("This vehicle doesn't have gears!");
        }
    }

    public void engageParkingBrake() {
        if (hasEngine) {
            System.out.println("Parking brake engaged");
        } else {
            System.out.println("This vehicle doesn't have a parking brake!");
        }
    }

    // Windshield methods (not applicable to motorcycles, bicycles)
    public void activateWindshieldWipers() {
        if (hasWindshield) {
            System.out.println("Windshield wipers activated");
        } else {
            System.out.println("This vehicle doesn't have a windshield!");
        }
    }

    public void cleanWindshield() {
        if (hasWindshield) {
            System.out.println("Windshield cleaned");
        } else {
            System.out.println("This vehicle doesn't have a windshield!");
        }
    }

    // GPS and entertainment (not applicable to bicycles)
    public void setGPSDestination(String destination) {
        if (hasGPS) {
            System.out.println("GPS destination set to: " + destination);
        } else {
            System.out.println("This vehicle doesn't have GPS!");
        }
    }

    public void playStereo() {
        if (hasStereo) {
            System.out.println("Stereo playing");
        } else {
            System.out.println("This vehicle doesn't have a stereo!");
        }
    }

    // Common methods that should work for all vehicles
    public void accelerate(double amount) {
        currentSpeed = Math.min(currentSpeed + amount, maxSpeed);
        System.out.println("Speed: " + currentSpeed + " km/h");
    }

    public void brake(double amount) {
        currentSpeed = Math.max(currentSpeed - amount, 0);
        System.out.println("Speed: " + currentSpeed + " km/h");
    }

    public abstract void displayInfo();
}

// Car class - uses most inherited methods
class Car extends Vehicle {
    private String bodyType;
    private boolean hasSunroof;

    public Car(String make, String model, int year, String bodyType) {
        super(make, model, year);
        this.bodyType = bodyType;
        this.hasEngine = true;
        this.engineSize = 2.0;
        this.fuelType = "Gasoline";
        this.numberOfWheels = 4;
        this.numberOfDoors = 4;
        this.seatingCapacity = 5;
        this.transmissionType = "Automatic";
        this.hasWindshield = true;
        this.hasSeatbelts = true;
        this.hasAirConditioning = true;
        this.hasStereo = true;
        this.hasGPS = true;
        this.maxSpeed = 200;
        this.fuelCapacity = 50;
    }

    @Override
    public void displayInfo() {
        System.out.println("Car: " + make + " " + model + " (" + year + ")");
        System.out.println("Body Type: " + bodyType);
        System.out.println("Doors: " + numberOfDoors + ", Seats: " + seatingCapacity);
    }
}

// Motorcycle class - REFUSES many inherited methods
class Motorcycle extends Vehicle {
    private String bikeType;
    private boolean hasHelmetStorage;

    public Motorcycle(String make, String model, int year, String bikeType) {
        super(make, model, year);
        this.bikeType = bikeType;
        this.hasEngine = true;
        this.engineSize = 0.6;
        this.fuelType = "Gasoline";
        this.numberOfWheels = 2;
        this.numberOfDoors = 0; // Motorcycles don't have doors!
        this.seatingCapacity = 2;
        this.transmissionType = "Manual";
        this.hasWindshield = false; // Most motorcycles don't have windshields
        this.hasSeatbelts = false; // Motorcycles don't have seatbelts!
        this.hasAirConditioning = false; // Motorcycles don't have AC!
        this.hasStereo = false; // Most don't have stereos
        this.hasGPS = false; // Most don't have built-in GPS
        this.maxSpeed = 180;
        this.fuelCapacity = 15;
    }

    // Motorcycle inherits methods it can't use:
    // - openDoor(), closeDoor(), lockAllDoors()
    // - turnOnAC(), setACTemperature()
    // - activateWindshieldWipers(), cleanWindshield()
    // - setGPSDestination(), playStereo()

    @Override
    public void displayInfo() {
        System.out.println("Motorcycle: " + make + " " + model + " (" + year + ")");
        System.out.println("Type: " + bikeType);
        System.out.println("Seats: " + seatingCapacity);
    }
}

// Bicycle class - REFUSES most inherited methods!
class Bicycle extends Vehicle {
    private int numberOfGears;
    private String frameType;
    private boolean hasBasket;

    public Bicycle(String make, String model, int year) {
        super(make, model, year);
        this.numberOfGears = 21;
        this.frameType = "Mountain";
        this.hasEngine = false; // Bicycles don't have engines!
        this.fuelType = "None"; // Human-powered
        this.numberOfWheels = 2;
        this.numberOfDoors = 0;
        this.seatingCapacity = 1;
        this.transmissionType = null; // No transmission
        this.hasWindshield = false;
        this.hasSeatbelts = false;
        this.hasAirConditioning = false;
        this.hasStereo = false;
        this.hasGPS = false;
        this.maxSpeed = 40;
    }

    // Bicycle inherits MANY methods it can't use:
    // - startEngine(), stopEngine(), changeOil(), checkEngineTemperature()
    // - refuel(), getFuelEfficiency(), checkFuelLevel()
    // - openDoor(), closeDoor(), lockAllDoors()
    // - turnOnAC(), setACTemperature()
    // - shiftGear() (wrong kind of gearing), engageParkingBrake()
    // - activateWindshieldWipers(), cleanWindshield()
    // - setGPSDestination(), playStereo()

    public void adjustSeat() {
        System.out.println("Bicycle seat adjusted");
    }

    public void checkTirePressure() {
        System.out.println("Tire pressure checked");
    }

    @Override
    public void displayInfo() {
        System.out.println("Bicycle: " + make + " " + model + " (" + year + ")");
        System.out.println("Gears: " + numberOfGears + ", Frame: " + frameType);
    }
}

// Electric Scooter - REFUSES many methods
class ElectricScooter extends Vehicle {
    private double batteryCapacity;
    private double batteryLevel;
    private boolean isFoldable;

    public ElectricScooter(String make, String model, int year) {
        super(make, model, year);
        this.batteryCapacity = 500; // Wh
        this.batteryLevel = 100;
        this.isFoldable = true;
        this.hasEngine = false; // Electric motor, not traditional engine
        this.fuelType = "Electric";
        this.numberOfWheels = 2;
        this.numberOfDoors = 0;
        this.seatingCapacity = 1;
        this.transmissionType = null;
        this.hasWindshield = false;
        this.hasSeatbelts = false;
        this.hasAirConditioning = false;
        this.hasStereo = false;
        this.hasGPS = false;
        this.maxSpeed = 25;
    }

    // Electric Scooter refuses methods like:
    // - changeOil() (electric, no oil)
    // - refuel() (uses battery, not fuel)
    // - All door methods
    // - All climate control methods
    // - Transmission methods
    // - Windshield methods

    public void chargeBattery(double amount) {
        batteryLevel = Math.min(batteryLevel + amount, 100);
        System.out.println("Battery charged to " + batteryLevel + "%");
    }

    public void fold() {
        if (isFoldable) {
            System.out.println("Scooter folded");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Electric Scooter: " + make + " " + model + " (" + year + ")");
        System.out.println("Battery: " + batteryLevel + "%, Foldable: " + isFoldable);
    }
}

// Demo class showing the refused bequest problem

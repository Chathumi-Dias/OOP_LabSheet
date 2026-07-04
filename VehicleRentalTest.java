package Lab5.Question2;

public class VehicleRentalTest {

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("V001", "Toyota");
        Car c1 = new Car("C001", "Honda");
        Bike b1 = new Bike("B001", "Yamaha");

        System.out.println("=== VEHICLE ===");
        v1.displayVehicleInfo();
        System.out.println("Rental Cost (5 days): " + v1.calculateRentalCost(5));

        System.out.println("\n=== CAR ===");
        c1.displayVehicleInfo();
        System.out.println("Rental Cost (5 days): " + c1.calculateRentalCost(5));

        System.out.println("\n=== BIKE ===");
        b1.displayVehicleInfo();
        System.out.println("Rental Cost (5 days): " + b1.calculateRentalCost(5));

        // This shows METHOD OVERRIDING (Runtime Polymorphism)
        // Same method name → different outputs depending on object type
    }
}
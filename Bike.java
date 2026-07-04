
package Lab5.Question2;

public class Bike extends Vehicle {

    public Bike(String vehicleNumber, String brand) {
        super(vehicleNumber, brand);
    }

    @Override
    public double calculateRentalCost(int days) {
        return days * 800.0; // Bike is cheaper than Car
    }

}
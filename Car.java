package Lab5.Question2;

public class Car extends Vehicle {

    public Car(String vehicleNumber, String brand) {
        super(vehicleNumber, brand);
    }

    @Override
    public double calculateRentalCost(int days) {
        return days * 1500.0; // Car is more expensive
    }

}

package Lab5.Question2;

public class Vehicle {

    private String vehicleNumber;
    protected String brand;

    public Vehicle(String vehicleNumber, String brand) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
    }

    public void displayVehicleInfo() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
    }

    public double calculateRentalCost(int days) {
        return days * 1000.0;
    }
}
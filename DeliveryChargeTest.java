
package Lab5.Question1;

public class DeliveryChargeTest {

    public static void main(String[] args) {

        DeliveryChargeCalculator calculator = new DeliveryChargeCalculator();

        System.out.println("Base Charge: " +
                calculator.calculateCharge(1000.0));

        System.out.println("Base + Distance: " +
                calculator.calculateCharge(1000.0, 5.0));

        System.out.println("Base + Distance + Weight: " +
                calculator.calculateCharge(1000.0, 5.0, 10.0));

        System.out.println("Express Delivery: " +
                calculator.calculateCharge(1000.0, true));

        // This is compile-time polymorphism because Java selects
        // the correct overloaded method based on the method parameters.

    }

}

/*
 * Name: Dzikunu Edward
 * Student ID: 22493418
 * Question: 2 - Inheritance
 */

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 20.00),

            new Trotro("GT-4567-25", 18, 15.00,
                       "Madina - Legon"),

            new Taxi("GW-7890-24", 25.00, true),

            new IntercityBus("GS-2345-25", 50, 40.00,
                             "VIP Jeoun"),

            new VipBus("GR-6789-25", 45, 60.00,
                       "STC", true)
        };

        double distance = 20.0;

        System.out.println("===== VEHICLE FARE REPORT =====");

        for (Vehicle vehicle : vehicles) {

            System.out.println("\n" + vehicle.getDetails());

            System.out.printf("Fare for %.1f km: GHS %.2f%n",
                              distance,
                              vehicle.calculateFare(distance));
        }
    }
}

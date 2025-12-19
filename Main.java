public class Main {
    public static void main(String[] args) {
        Flight flight1 = new Flight("AB123", "New York", "Los Angeles", "2025-12-25");
        Passenger passenger1 = new Passenger("John Doe", "A12345678");

        Reservation reservation1 = new Reservation(flight1, passenger1);

        reservation1.displayReservationInfo();

        Flight flight2 = new Flight("AB123", "New York", "Los Angeles", "2025-12-25");
        Passenger passenger2 = new Passenger("John Doe", "A12345678");


        System.out.println("\nComparison of flight1 and flight2:");
        System.out.println(flight1.equals(flight2));
    }
}
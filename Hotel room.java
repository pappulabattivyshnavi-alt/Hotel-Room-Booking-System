import java.util.Scanner;
import java.util.ArrayList;

public class HotelBooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> bookings = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n1. Book Room");
            System.out.println("2. View Bookings");
            System.out.println("3. Exit");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Guest Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Number of Days: ");
                    int days = sc.nextInt();

                    if (days <= 0) {
                        System.out.println("Invalid Days");
                        break;
                    }

                    int total = days * 1500;

                    bookings.add(name + " | Days: " + days
                        + " | Bill: Rs." + total);

                    System.out.println("Room Booked Successfully!");
                    System.out.println("Total Bill: Rs." + total);
                    break;

                case 2:
                    if (bookings.isEmpty()) {
                        System.out.println("No Bookings Found");
                    } else {
                        for (String booking : bookings) {
                            System.out.println(booking);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 3);

        sc.close();
    }
}

import java.util.Scanner;

public class CinemaTicketSystem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int ticketPrice = 200;

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Yaş kontrolü
        if (age <= 0) {
            System.out.println("Invalid age!");
            scanner.close();
            return;
        }

        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();

        System.out.print("How many tickets do you want? ");
        int numberOfTickets = scanner.nextInt();

        if (numberOfTickets <= 0) {
            System.out.println("Invalid ticket count!");
            scanner.close();
            return;
        }

        System.out.print("Do you want popcorn? (true/false): ");
        boolean popcorn = scanner.nextBoolean();

        int total = ticketPrice * numberOfTickets;
        String discount = "0%";

        if (age < 12) {
            total = total - (total * 50 / 100);
            discount = "50%";
        } else if (age >= 65) {
            total = total - (total * 40 / 100);
            discount = "40%";
        } else if (isStudent) {
            total = total - (total * 30 / 100);
            discount = "30%";
        }

        if (popcorn) {
            total += 80;
        }

        // Sonuç
        System.out.println("\n========== CINEMA TICKET ==========");
        System.out.println("Customer      : " + name);
        System.out.println("Age           : " + age);
        System.out.println("Student       : " + isStudent);
        System.out.println("Ticket Count  : " + numberOfTickets);
        System.out.println("Ticket Price  : " + ticketPrice + " TL");
        System.out.println("Discount      : " + discount);
        System.out.println("Popcorn       : " + (popcorn ? "Yes (+80 TL)" : "No"));
        System.out.println("-----------------------------------");
        System.out.println("Total Price   : " + total + " TL");

        scanner.close();
    }
}
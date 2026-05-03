import java.util.Scanner;

public class User {

    private String username = "admin";
    private String password = "1234";

    public boolean login(String u, String p) {
        return username.equals(u) && password.equals(p);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User user = new User();

        System.out.println("===============================");
        System.out.println("   EVENT TICKET BOOKING SYSTEM ");
        System.out.println("===============================");

        System.out.print("Enter Username: ");
        String inputUser = sc.nextLine();
        System.out.print("Enter Password: ");
        String inputPass = sc.nextLine();

        if (user.login(inputUser, inputPass)) {
            System.out.println("\nLogin Successful! Welcome, " + inputUser);
            showMenu(sc);
        } else {
            System.out.println("\nInvalid Credentials! Access Denied.");
        }

        sc.close();
    }

    public static void showMenu(Scanner sc) {
        int choice;
        do {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Show Available Seats");
            System.out.println("2. Book a Ticket");
            System.out.println("3. Cancel a Ticket");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println(">> Showing available seats... (Logic under development)");
                    break;
                case 2:
                    System.out.println(">> Opening booking window... (Logic under development)");
                    break;
                case 3:
                    System.out.println(">> Opening cancellation window... (Logic under development)");
                    break;
                case 4:
                    System.out.println("Exiting the system. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 4);
    }
}
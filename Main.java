package TrainBookingSystem;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("\n\nWelcome to the Train Booking System!");
        // Additional code to initialize and run the booking system would go here

        // Options Possible
        // 1. Create a user
        // 2. Get user details
        // 3. Print all user details
        // 4. Book a ticket
        // 5. Cancel a ticket
        // 6. View booking history
        // 7. View Confirmed list
        // 8. View RAC list
        // 9. View Waiting list
        // 10. Exit

        // Classes to be created
        // 1. User
        // 2. Ticket abstract class
        // 3. BookingSystem class
        
        // User
        // - Attributes: userID, name, age, gender
        
        // Ticket abstract class
        // - Attributes: ticketID, userID, seatNumber, status
        // Tickets Possible: First class, Second class, Sleeper class

        // BookingSystem class
        // - Methods: createUser(), bookTicket(), cancelTicket(), viewBookingHistory(), viewConfirmedList(), viewRACList(), viewWaitingList()

        BookingSystem bookingSystem = BookingSystem.getInstance();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\n================================\n");
            System.out.println("\nSelect an option:");
            System.out.println("1. Create User");
            System.out.println("2. Get User Details");
            System.out.println("3. Print All User Details");
            System.out.println("4. Book Ticket");
            System.out.println("5. Cancel Ticket");
            System.out.println("6. View Booking History");
            System.out.println("7. View Confirmed List");
            System.out.println("8. View RAC List");
            System.out.println("9. View Waiting List");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            
            String userID;
            User user;
            switch (choice) {
                case 1:

                    System.out.print("Enter Name: ");
                    String name = scanner.next();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();

                    System.out.print("Enter Gender: ");
                    String gender = scanner.next();

                    user = bookingSystem.createUser(name, age, gender);
                    System.out.println("\nUser created successfully!\n");

                    user.printUserDetails();
                    break;

                case 2: 
                    System.out.print("Enter User ID: ");
                    userID = scanner.next();

                    user = bookingSystem.getUserByID(userID);
                    if (user != null) {
                        user.printUserDetails();
                    } else {
                        System.out.println("\nUser not found.\n");
                    }

                    break;

                case 3:
                    bookingSystem.printAllUserDetails();
                    break;
                case 4:
                    System.out.print("Enter User ID: ");
                    userID = scanner.next();

                    System.out.print("Enter Ticket Type (1: FIRST_CLASS, 2: SECOND_CLASS, 3: SLEEPER_CLASS): ");
                    int typeChoice = scanner.nextInt();
                    TicketType type = null;

                    if (typeChoice == 1) {
                        type = TicketType.FIRST_CLASS;
                    } else if (typeChoice == 2) {
                        type = TicketType.SECOND_CLASS;
                    } else if (typeChoice == 3) {
                        type = TicketType.SLEEPER_CLASS;
                    } else {
                        System.out.println("\nInvalid ticket type choice.\n");
                        break;
                    }

                    Ticket ticket = bookingSystem.bookTicket(userID, type);
                    if (ticket != null) {
                        System.out.println("\nTicket booked successfully!\n");
                        ticket.printTicketDetails();
                    } else {
                        System.out.println("\nFailed to book ticket.\n");
                    }

                    break;
                case 5:
                    System.out.print("Enter Ticket ID to cancel: ");
                    String ticketID = scanner.next();

                    boolean cancelled = bookingSystem.cancelTicket(ticketID);

                    if (cancelled) {
                        System.out.println("\nTicket cancelled successfully.\n");
                    } else {
                        System.out.println("\nFailed to cancel ticket.\n");
                    }

                    break;
                case 6:
                    bookingSystem.viewBookingHistory();
                    break;
                case 7:
                    bookingSystem.viewConfirmedList();
                    break;
                case 8:
                    bookingSystem.viewRACList();
                    break;
                case 9:
                    bookingSystem.viewWaitingList();
                    break;
                case 10:
                    System.out.println("\nExiting the system. Goodbye!");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("\nInvalid choice. Please try again.\n");
                    break;
            }
        }
    }
}

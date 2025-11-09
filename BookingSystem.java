package TrainBookingSystem;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BookingSystem {
    
    private static BookingSystem instance = null;

    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Ticket> tickets = new ArrayList<>();

    private static final int CONFIRMED_LIMIT = 3;
    private static final int RAC_LIMIT = 1;
    private static final int WAITING_LIMIT = 1;

    private Queue<Ticket> confirmedList = new LinkedList<>();
    private Queue<Ticket> racList = new LinkedList<>();
    private Queue<Ticket> waitingList = new LinkedList<>();


    private BookingSystem() {
        // Private constructor to prevent instantiation
    }

    public static BookingSystem getInstance() {
        if (instance == null) {
            instance = new BookingSystem();
        }
        return instance;
    }

    public User createUser(String name, int age, String gender) {
        String userID = "USER" + String.format("%05d", users.size() + 1);
        User user = new User(userID, name, age, gender);
        users.add(user);
        return user;
    }

    public User getUserByID(String userID) {
        for (User user: users) {
            if (user.getUserID().equals(userID)) {
                return user;
            }
        }
        return null; // User not found
    }

    public void printAllUserDetails() {
        if (users.isEmpty()) {
            System.out.println("\nNo users found.\n");
            return;
        }

        System.out.println("\nAll User Details: \n");

        for (User user: users) {
            user.printUserDetails();
            System.out.println("\n-----\n");
        }
    }

    public Ticket bookTicket(String userID, TicketType ticketType) {
        // Implementation to book a ticket based on ticketType
        // This is a placeholder implementation

        Ticket ticket;
        if (confirmedList.size() < CONFIRMED_LIMIT) {
            // Book in confirmed list
            ticket = TicketFactory.createTicket(ticketType, userID, TicketStatus.CONFIRMED);
            tickets.add(ticket);
            confirmedList.add(ticket);

            System.out.println("Ticket booked in Confirmed list.");
        } else if (racList.size() < RAC_LIMIT) {
            // Book in RAC list
            ticket = TicketFactory.createTicket(ticketType, userID, TicketStatus.RAC);
            tickets.add(ticket);
            racList.add(ticket);

            System.out.println("Ticket booked in RAC list.");
        } else if (waitingList.size() < WAITING_LIMIT) {
            // Book in waiting list
            ticket = TicketFactory.createTicket(ticketType, userID, TicketStatus.WAITING_LIST);
            tickets.add(ticket);
            waitingList.add(ticket);
            
            System.out.println("Ticket booked in Waiting list.");
        } else {
            System.out.println("No tickets available");
            return null;
        }
        
        return ticket;
    }

    public boolean cancelTicket(String ticketID) {
        // Implementation to cancel a ticket based on ticketID
        // This is a placeholder implementation

        for (Ticket ticket : tickets) {

            if (ticket.getTicketID().equals(ticketID)) {
                TicketStatus status = ticket.getStatus();

                if (status == TicketStatus.CANCELLED) {
                    System.out.println("Ticket is already cancelled.");
                    return false;
                }

                if (status == TicketStatus.CONFIRMED) {
                    confirmedList.remove(ticket);
                    
                    if (!racList.isEmpty()) {
                        Ticket racTicket = racList.poll();
                        racTicket.setStatus(TicketStatus.CONFIRMED);
                        confirmedList.add(racTicket);

                        if (!waitingList.isEmpty()) {
                            Ticket waitingTicket = waitingList.poll();
                            waitingTicket.setStatus(TicketStatus.RAC);
                            racList.add(waitingTicket);
                        }
                    }
                } else if (status == TicketStatus.RAC) {
                    racList.remove(ticket);

                    if (!waitingList.isEmpty()) { // Move one from waiting to RAC
                        Ticket waitingTicket = waitingList.poll();
                        waitingTicket.setStatus(TicketStatus.RAC);
                        racList.add(waitingTicket);
                    } 

                } else if (status == TicketStatus.WAITING_LIST) {
                    waitingList.remove(ticket);
                }

                ticket.setStatus(TicketStatus.CANCELLED);
                System.out.println("Ticket cancelled successfully.");
                return true;
            }
        }
        System.out.println("Ticket not found.");
        return false;
    }

    public void viewBookingHistory(String userID) {
        // Implementation to view booking history for a user
        System.out.println("Booking History for User ID: " + userID);
        for (Ticket ticket : tickets) {
            if (ticket.getUserID().equals(userID)) {
                ticket.printTicketDetails();
                System.out.println("-----");
            }
        }
    }

    public void viewConfirmedList() {

        if (confirmedList.isEmpty()) {
            System.out.println("\nNo tickets in Confirmed List.\n");
            return;
        }

        System.out.println("\nConfirmed List:");

        for (Ticket ticket : confirmedList) {
            ticket.printTicketDetails();
            System.out.println("\n-----\n");
        }
    }

    public void viewRACList() {

        if (racList.isEmpty()) {
            System.out.println("\nNo tickets in RAC List.\n");
            return;
        }

        System.out.println("\nRAC List:");

        for (Ticket ticket : racList) {
            ticket.printTicketDetails();
            System.out.println("\n-----\n");
        }
    }

    public void viewWaitingList() {

        if (waitingList.isEmpty()) {
            System.out.println("\nNo tickets in Waiting List.\n");
            return;
        }

        System.out.println("\nWaiting List:");

        for (Ticket ticket : waitingList) {
            ticket.printTicketDetails();
            System.out.println("\n-----\n");
        }
    }

    public void viewBookingHistory() {
        System.out.println("\nOverall Booking History:");
        for (Ticket ticket : tickets) {
            ticket.printTicketDetails();
            System.out.println("\n-----\n");
        }
    }

}

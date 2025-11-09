package TrainBookingSystem;

public class TicketFactory {

    private static int ticketNumber = 0;
    
    public static Ticket createTicket(TicketType type, String userID, TicketStatus status) {
        Ticket ticket = null;
        String ticketID = generateTicketID();

        if (type == TicketType.FIRST_CLASS) {
            ticket = new FirstClassTicket(ticketID, userID, status);
        } else if (type == TicketType.SECOND_CLASS) {
            ticket = new SecondClassTicket(ticketID, userID, status);
        } else if (type == TicketType.SLEEPER_CLASS) {
            ticket = new SleeperClassTicket(ticketID, userID, status);
        }

        return ticket;
    }


    public static String generateTicketID() {
        ticketNumber++;
        return "TICKET" + String.format("%05d", ticketNumber);
    }
}

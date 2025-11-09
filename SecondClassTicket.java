package TrainBookingSystem;

public class SecondClassTicket extends Ticket {
    private String pricePerKM = "50";

    public SecondClassTicket(String ticketID, String userID, TicketStatus status) {
        this.ticketID = ticketID;
        this.userID = userID;
        this.status = status;
    }

    public String getPricePerKM() {
        return pricePerKM;
    }
}

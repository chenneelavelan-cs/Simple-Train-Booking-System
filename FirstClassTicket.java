package TrainBookingSystem;

public class FirstClassTicket extends Ticket {
    private String pricePerKM = "100";

    public FirstClassTicket(String ticketID, String userID, TicketStatus status) {
        this.ticketID = ticketID;
        this.userID = userID;
        this.status = status;
    }

    public String getPricePerKM() {
        return pricePerKM;
    }
}

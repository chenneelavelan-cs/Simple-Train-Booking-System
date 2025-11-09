package TrainBookingSystem;

public class SleeperClassTicket extends Ticket {
    private String pricePerKM = "75";

    public SleeperClassTicket(String ticketID, String userID, TicketStatus status) {
        this.ticketID = ticketID;
        this.userID = userID;
        this.status = status;
    }

    public String getPricePerKM() {
        return pricePerKM;
    }
}

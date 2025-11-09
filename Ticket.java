package TrainBookingSystem;

public abstract class Ticket {

    protected String ticketID;
    protected String userID;
    protected TicketStatus status;

    public String getTicketID() {
        return ticketID;
    }

    public String getUserID() {
        return userID;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public abstract String getPricePerKM();


    public void printTicketDetails() {
        System.out.println("Ticket ID: " + getTicketID());
        System.out.println("User ID: " + getUserID());
        System.out.println("Status: " + getStatus());
        System.out.println("Price per KM: " + getPricePerKM());
    }

    public void updateStatus(TicketStatus newStatus) {
        // Implementation to update status
        setStatus(newStatus);
    }
    
    public int calcFeeForDistance(int distance) {
        int pricePerKMInt = Integer.parseInt(getPricePerKM());
        return pricePerKMInt * distance;
    }

    public boolean isConfirmed() {
        return getStatus() == TicketStatus.CONFIRMED;
    }
}

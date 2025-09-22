package ticket.booking.entities;

import java.util.Date;

public class Ticket {

    private String ticketId;
    private String userId;
    private String source;
    private String dest;
    private Date dateOfTravel;
    private Train train;

    public Ticket() {
    }

    public Ticket(Train train, Date dateOfTravel, String dest, String source, String userId, String ticketId) {
        this.train = train;
        this.dateOfTravel = dateOfTravel;
        this.dest = dest;
        this.source = source;
        this.userId = userId;
        this.ticketId = ticketId;
    }

    public String getTicketInfo()
    {
        return String.format("Ticket ID: %s belongs to User %s from %s to %s on %s",ticketId,userId,source,dest,dateOfTravel);
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDest() {
        return dest;
    }

    public void setDest(String dest) {
        this.dest = dest;
    }

    public Date getDateOfTravel() {
        return dateOfTravel;
    }

    public void setDateOfTravel(Date dateOfTravel) {
        this.dateOfTravel = dateOfTravel;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }
}

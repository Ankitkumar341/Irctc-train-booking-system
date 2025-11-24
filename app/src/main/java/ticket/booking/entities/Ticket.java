package ticket.booking.entities;

import java.util.Date;

public class Ticket {
    private String ticketId ;
    private String userId ;

    private  String source ;

    private String destination ;
    private Date  datOfTravel ;
    private Train train ;

    public Ticket(String ticketId, String userId, String source, String destination, Date datOfTravel, Train train) {
        this.ticketId = ticketId;
        this.userId = userId;
        this.source = source;
        this.destination = destination;
        this.datOfTravel = datOfTravel;
        this.train = train;
    }

    public Ticket() {
        // Default constructor for Jackson
    }

    @com.fasterxml.jackson.annotation.JsonIgnore
    public String getTicketInfo(){
       return String.format("Ticket ID: %s belongs to User %s from %s to %s on %s Train: %s" , ticketId ,userId,source,destination,datOfTravel,train.getTrainInfo()) ;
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

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Date getDatOfTravel() {
        return datOfTravel;
    }

    public void setDatOfTravel(Date datOfTravel) {
        this.datOfTravel = datOfTravel;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }
}

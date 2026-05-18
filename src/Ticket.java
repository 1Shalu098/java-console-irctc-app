public class Ticket {
    private int ticketId;

    private User user;

    private Train train;

    private  int seatbooked;
    private static int counter = 1001;

    public Ticket(User user, Train train, int seatbooked) {
        this.ticketId = counter++;
        this.ticketId = ticketId;
        this.user = user;
        this.train = train;
        this.seatbooked = seatbooked;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public int getSeatbooked() {
        return seatbooked;
    }

    public void setSeatbooked(int seatbooked) {
        this.seatbooked = seatbooked;
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Ticket.counter = counter;
    }
    public String toString(){
        return "ticket ID: "+ticketId+ "|Train:"+
                train.getTrainName()+"| Route: "+train.getSource()+ " ->"+train.getDestination()
                + "|Seats: "+seatbooked+"|booked by: "+user.getFullname();
    }
}

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {

    private List<Train> trainList = new ArrayList<>();

    private List<Ticket> ticketList = new ArrayList<>();

    public BookingService() {
        trainList.add(new Train(101, "Rajdhani Express", "Bhopal", "Delhi", 100));
        trainList.add(new Train(103, "danapur Express", "Bhopal", "patna", 60));
        trainList.add(new Train(105, "new Express", "Bhopal", "Nagpur", 70));
        trainList.add(new Train(203, "kashmir Express", "delhi", "Kashmir", 100));
        trainList.add(new Train(132, "satabde Express", "delhi", "patna", 100));
        trainList.add(new Train(113, "new Express", "Bhopal", "nagpur", 90));
        trainList.add(new Train(102, "bhopal Express", "delhi", "Bhopal", 80));


    }

    public List<Train> SearchTtrain(String Source, String Destination) {
        List<Train> res = new ArrayList<>();
        for (Train tain : trainList) {
            if (tain.getSource().equalsIgnoreCase(Source) && tain.getDestination().equalsIgnoreCase(Destination)) {
                res.add(tain);
            }
        }
        return res;
    }

    public Ticket bookTicket(User user, int trainId, int seatCount){
        for(Train train: trainList){
           if(train.getTrainId()== trainId){
               if (train.bookSets(seatCount)){
                   Ticket ticket = new Ticket(user,train, seatCount);
                   ticketList.add(ticket);
                   return ticket;

               }else {
                   System.out.println("NO enough seat available");
                   return null;
               }
           }
        }
        System.out.println("Train ID not fount ");
        return null;
    }
    public  List<Ticket> getTicketByUser(User user){
        List<Ticket> res = new ArrayList<>();
        for (Ticket ticket:ticketList){
            if (ticket.getUser().getUserName().equalsIgnoreCase(user.getUserName()))
            {
                res.add(ticket);
            }
        }
        return res;
    }
    public boolean cancelTicket(int ticketId , User user)
    {
        Iterator<Ticket> iterator = ticketList.listIterator();
        while(iterator.hasNext()){
            Ticket ticket = iterator.next();
            if(ticket.getTicketId()== ticketId &&
            ticket.getUser().getUserName().equalsIgnoreCase(user.getUserName())){
                Train train = ticket.getTrain();
                train.cancelSets(ticket.getSeatbooked());
                iterator.remove();
                System.out.println("Ticket "+ ticketId + " cancelled Successfully");
                return true;
            }
        }
        System.out.println("Ticket not found or does not belong to current user");
        return false;
    }
    public void listAllTrains(){
        System.out.println("List of all trains: ");
        for(Train train :trainList){
            System.out.println(train);
        }
    }
}

import java.util.List;
import java.util.Scanner;

public class IRCTCAPP {

    private final Scanner scanner = new Scanner(System.in);

     private  final UserService userService = new UserService();
     private final BookingService bookingService = new BookingService();


    public static void main(String[] args) {

        new IRCTCAPP().start();
    }

    public void start(){

        while (true){
            System.out.println("\n------Welcome to IRCTC APP------");
            if (!userService.isLoggenIn())
            {
                System.out.println("1. Register:");
                System.out.println("2. login:");
                System.out.println("3. Exit:");
                System.out.println("Enter choice:");
                int choice = scanner.nextInt();

                switch (choice)
                {
                    case 1 -> register();
                    case 2 -> login();
                    case 3 -> exitApp();
                    default -> System.out.println("Invalid choice");

                }
            }
            else {
               showUserMenu();
            }
        }
    }

    public  void register(){
        System.out.println("Enter username: ");
        String username = scanner.next();
        System.out.println("Enter password: ");
        String password = scanner.next();
        System.out.println("Enter Full name: ");
         scanner.nextLine();
         String fullName = scanner.nextLine();
        System.out.println("Enter contact: ");
        String contact = scanner.next();

        userService.registerUser(username, password, fullName, contact);

    }
    public void login(){
        System.out.println("Enter username: ");
        String username = scanner.next();
        System.out.println("Enter password: ");
        String password = scanner.next();
        userService.loginUser(username, password);
    }

    private void showUserMenu(){
        while(userService.isLoggenIn())
        {
            System.out.println("\n -----user Menu -----");
            System.out.println("1. Search trains:");
            System.out.println("2. Book Tickets:");
            System.out.println("3. View My Tickets:");
            System.out.println("4. Cancel Tickets:");
            System.out.println("5. view All Trains:");
            System.out.println("6. logout:");
            System.out.println("Enter Choice:");

            int choice = scanner.nextInt();
            switch (choice)
            {
                case 1-> searchTrain();
                case 2-> bookTicket();
                case 3-> viewMyTicket();
                case 4-> cancelTicket();
                case 5-> bookingService.listAllTrains();
                case 6-> userService.LongOutUser();
                default -> System.out.println("Invalid choice");
            }


        }
    }
    private  void searchTrain(){
        System.out.println("Enter source Station: ");
        String source = scanner.next();
        System.out.println("Enter destination station: ");
        String destination = scanner.next();

        List<Train> trains = bookingService.SearchTtrain(source, destination);
        if(trains.isEmpty()){
            System.out.println("No Train Found between "+source+"and"+ destination);
            return;
        }
        System.out.println("Train Found : ");
        for (Train train:trains){
            System.out.println(train);
        }
        System.out.println("Do you want to book ticket ? (yes/no): ");
        String choice = scanner.next();
        if(choice.equalsIgnoreCase("yes")){
            System.out.println("Enter Train ID to book: ");
            int trianID = scanner.nextInt();
            System.out.println("Enter number of seats to book: ");
            int seats = scanner.nextInt();

            Ticket ticket = bookingService.bookTicket(userService.GetCurrentUser(),trianID,seats);
            if(ticket!=null)
            {
                System.out.println("booking successful!");
                System.out.println(ticket);
            }
        }
        else {
            System.out.println("Returning to user menu....");
        }
    }

    private void bookTicket(){
        System.out.println("Enter source Station: ");
        String source = scanner.next();
        System.out.println("Enter destination station: ");
        String destination = scanner.next();
        List<Train> trains = bookingService.SearchTtrain(source, destination);
        if(trains.isEmpty()){
            System.out.println("No Train Found between "+source+"and"+ destination);
            return;
        }
        System.out.println("Available triana: ");
        for (Train train: trains){
            System.out.println(train);
        }
        System.out.println(" Enter Train Id to book");
        int trianID = scanner.nextInt();
        System.out.println("Enter number of seats to book: ");
        int seats = scanner.nextInt();
        Ticket ticket = bookingService.bookTicket(userService.GetCurrentUser(),trianID,seats);
        if (ticket!=null)
        {
            System.out.println(" booking successful!");
            System.out.println(ticket);

        }

    }

    private void viewMyTicket(){
        List<Ticket> ticketByUser = bookingService.getTicketByUser(userService.GetCurrentUser());
        if (ticketByUser.isEmpty())
        {
            System.out.println(" No ticket booking yet");

        }
        else {
            System.out.println("your Tickets: ");
            for (Ticket ticket:ticketByUser){
                System.out.println(ticket);
            }
        }
    }

    private  void cancelTicket(){

        System.out.println("Enter Ticket Id to cancel: ");
        int ticketID = scanner.nextInt();
        bookingService.cancelTicket(ticketID,userService.GetCurrentUser());

    }
    private  void exitApp(){
        System.out.println(" Thank you for using IRCTC App ");
        System.exit(0);
    }
}

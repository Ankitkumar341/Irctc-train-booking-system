package ticket.booking;

import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.services.UserBookingServices;
import ticket.booking.util.UserServicesUtil;

import java.io.IOException;
import java.util.*;

public class App {

    public static void main(String[] args) {

        System.out.println("Running Train Booking System");
        Scanner scanner = new Scanner(System.in);
        int option = 0;
        UserBookingServices userBookingServices;

        try {
           userBookingServices = new  UserBookingServices();

        }catch (IOException ex){
            System.out.println("There is something wrong: " + ex.getMessage());
            scanner.close();
            return;
        }

        try {
            while(option!=7){
                System.out.println("Choose option");
                System.out.println("1. Sign Up");
                System.out.println("2. Login");
                System.out.println("3. Fetch Booking");
                System.out.println("4. search Train");
                System.out.println("5. Book Seat");
                System.out.println("6. Cancel my Booking");
                System.out.println("7. Exit the App");
                
                try {
                    String input = scanner.nextLine().trim();
                    if (input.isEmpty()) {
                        continue;
                    }
                    option = Integer.parseInt(input);
                    
                    if (option < 1 || option > 7) {
                        System.out.println("Invalid input. Please enter a number between 1-7.");
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number between 1-7.");
                    continue;
                }
            switch (option){
                case 1 :
                    System.out.println("Enter the Username to SignUp");
                    String nameToSignUp = scanner.nextLine().trim();

                    System.out.println("Enter the Password to SignUp");
                    String passwordToSignUp = scanner.nextLine().trim();

                    User userToSignUp =  new User(nameToSignUp , passwordToSignUp , UserServicesUtil.hashedPassword(passwordToSignUp),
                            new ArrayList<>() , UUID.randomUUID().toString());
                    userBookingServices.signUp(userToSignUp);
                    break;
                case 2:
                    System.out.println("Enter Username to Login:");
                    String nameToLogin = scanner.nextLine().trim();

                    System.out.println("Enter Password:");
                    String passwordToLogin = scanner.nextLine().trim();

                    User userToLogin = new User(nameToLogin, passwordToLogin, null, new ArrayList<>(), null);
                    try {
                        userBookingServices = new UserBookingServices(userToLogin);
                        if (userBookingServices.loginUser()) {
                            System.out.println("Login successful!");
                        } else {
                            System.out.println("Login failed! Invalid username or password.");
                            userBookingServices = new UserBookingServices(); // Reset to guest user
                        }
                    } catch (IOException ex) {
                        System.out.println("Error during login: " + ex.getMessage());
                        return;
                    }
                    break;

                case 3:
                    System.out.println("Fetching Your Bookings...");
                    if (userBookingServices.getCurrentUser() != null) {
                        userBookingServices.fetchBooking();
                    } else {
                        System.out.println("Please login first to view your bookings!");
                    }
                    break;

                case 4:
                    System.out.println("Type Your Source Station:");
                    String source = scanner.nextLine().trim();
                    System.out.println("Type Your Destination Station:");
                    String destination = scanner.nextLine().trim();

                    List<Train> trains = userBookingServices.getTrains(source, destination);
                    if (trains.isEmpty()) {
                        System.out.println("No trains found for the given route.");
                    } else {
                        System.out.println("Available trains:");
                        for (int i = 0; i < trains.size(); i++) {
                            System.out.println((i + 1) + ". " + trains.get(i).getTrainInfo());
                        }
                    }
                    break;

                case 5:
                    if (userBookingServices.getCurrentUser() == null) {
                        System.out.println("Please login first to book a seat!");
                        break;
                    }

                    System.out.println("Enter source station:");
                    String bookingSource = scanner.nextLine().trim();
                    System.out.println("Enter destination station:");
                    String bookingDestination = scanner.nextLine().trim();

                    List<Train> availableTrains = userBookingServices.getTrains(bookingSource, bookingDestination);
                    if (availableTrains.isEmpty()) {
                        System.out.println("No trains available for this route.");
                        break;
                    }

                    System.out.println("Available trains:");
                    for (int i = 0; i < availableTrains.size(); i++) {
                        System.out.println((i + 1) + ". " + availableTrains.get(i).getTrainInfo());
                    }

                    System.out.println("Select train number (1-" + availableTrains.size() + "):");
                    int trainChoice;
                    try {
                        String trainInput = scanner.nextLine().trim();
                        trainChoice = Integer.parseInt(trainInput) - 1;
                        if (trainChoice < 0 || trainChoice >= availableTrains.size()) {
                            System.out.println("Invalid train selection.");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a valid number.");
                        break;
                    }

                    Train selectedTrain = availableTrains.get(trainChoice);
                    List<List<Integer>> seats = userBookingServices.fetchSeats(selectedTrain);
                    
                    System.out.println("Available seats (0 = available, 1 = booked):");
                    for (int i = 0; i < seats.size(); i++) {
                        System.out.print("Row " + (i + 1) + ": ");
                        for (int j = 0; j < seats.get(i).size(); j++) {
                            System.out.print(seats.get(i).get(j) + " ");
                        }
                        System.out.println();
                    }

                    System.out.println("Enter row number (1-" + seats.size() + "):");
                    int row;
                    int seat;
                    try {
                        String rowInput = scanner.nextLine().trim();
                        row = Integer.parseInt(rowInput) - 1;
                        System.out.println("Enter seat number (1-" + seats.get(0).size() + "):");
                        String seatInput = scanner.nextLine().trim();
                        seat = Integer.parseInt(seatInput) - 1;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter valid numbers.");
                        break;
                    }

                    try {
                        if (userBookingServices.bookTrainSeat(selectedTrain, row, seat, bookingSource, bookingDestination)) {
                            System.out.println("Seat booked successfully!");
                        } else {
                            System.out.println("Failed to book seat. Either seat is already booked or invalid seat selection.");
                        }
                    } catch (IOException e) {
                        System.out.println("Error while booking seat: " + e.getMessage());
                    }
                    break;

                case 6:
                    if (userBookingServices.getCurrentUser() == null) {
                        System.out.println("Please login first to cancel bookings!");
                        break;
                    }

                    System.out.println("Your current bookings:");
                    userBookingServices.fetchBooking();
                    
                    System.out.println("Enter the Ticket ID to cancel:");
                    String ticketToCancel = scanner.nextLine().trim();
                    
                    if (userBookingServices.cancelBooking(ticketToCancel)) {
                        System.out.println("Booking cancelled successfully!");
                    } else {
                        System.out.println("Failed to cancel booking. Please check the ticket ID.");
                    }
                    break;

                case 7:
                    System.out.println("Thank you for using IRCTC Booking System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose between 1-7.");
                    break;
            }
        }
        } finally {
            scanner.close();
        }
    }
}

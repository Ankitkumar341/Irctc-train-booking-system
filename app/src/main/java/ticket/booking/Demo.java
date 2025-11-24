package ticket.booking;

import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.services.UserBookingServices;
import ticket.booking.util.UserServicesUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Demo {
    public static void main(String[] args) {
        System.out.println("=== IRCTC Booking System Demo ===\n");
        
        try {
            // Initialize services
            UserBookingServices userBookingServices = new UserBookingServices();
            System.out.println("✓ System initialized successfully");
            
            // Demo 1: Create a new user
            System.out.println("\n--- Demo 1: User Registration ---");
            User newUser = new User("demo_user", "demo123", 
                UserServicesUtil.hashedPassword("demo123"), 
                new ArrayList<>(), 
                UUID.randomUUID().toString());
            
            boolean signupSuccess = userBookingServices.signUp(newUser);
            if (signupSuccess) {
                System.out.println("✓ User registration successful");
            }
            
            // Demo 2: Login with the new user
            System.out.println("\n--- Demo 2: User Login ---");
            UserBookingServices loginService = new UserBookingServices(newUser);
            boolean loginSuccess = loginService.loginUser();
            if (loginSuccess) {
                System.out.println("✓ Login successful for user: " + newUser.getName());
            }
            
            // Demo 3: Search trains
            System.out.println("\n--- Demo 3: Train Search ---");
            List<Train> trains = loginService.getTrains("bangalore", "delhi");
            System.out.println("Found " + trains.size() + " train(s):");
            for (Train train : trains) {
                System.out.println("  - " + train.getTrainInfo());
                System.out.println("    Stations: " + String.join(" → ", train.getStations()));
            }
            
            // Demo 4: Book a seat
            if (!trains.isEmpty()) {
                System.out.println("\n--- Demo 4: Seat Booking ---");
                Train firstTrain = trains.get(0);
                
                // Find an available seat
                List<List<Integer>> seats = firstTrain.getSeats();
                boolean seatFound = false;
                int row = 0, seat = 0;
                
                for (int i = 0; i < seats.size() && !seatFound; i++) {
                    for (int j = 0; j < seats.get(i).size() && !seatFound; j++) {
                        if (seats.get(i).get(j) == 0) {
                            row = i;
                            seat = j;
                            seatFound = true;
                        }
                    }
                }
                
                if (seatFound) {
                    boolean bookingSuccess = loginService.bookTrainSeat(firstTrain, row, seat, "bangalore", "delhi");
                    if (bookingSuccess) {
                        System.out.println("✓ Seat booking successful!");
                    } else {
                        System.out.println("✗ Seat booking failed");
                    }
                } else {
                    System.out.println("✗ No available seats found on this train");
                }
            }
            
            // Demo 5: View bookings
            System.out.println("\n--- Demo 5: View Bookings ---");
            loginService.fetchBooking();
            
            System.out.println("\n=== Demo completed successfully! ===");
            
        } catch (IOException e) {
            System.out.println("✗ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("✗ Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
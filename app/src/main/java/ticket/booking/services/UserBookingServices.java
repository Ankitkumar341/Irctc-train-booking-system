package ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.Ticket;
import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.util.UserServicesUtil;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.ArrayList;


public class UserBookingServices {


//    once login they can use all services
 private User user ;

// local user can also access the services
  private List<User> userList;

   private ObjectMapper objectMapper  = new   ObjectMapper() ;


    private static final String USER_PATH = "src/main/java/ticket/booking/localDb/users.json";

    private String getUserFilePath() {
       
        String[] possiblePaths = {
            USER_PATH, 
            "app/" + USER_PATH, 
            "../app/" + USER_PATH  
        };
        
        for (String path : possiblePaths) {
            File file = new File(path);
            if (file.exists()) {
                return path;
            }
        }
        
        
        return USER_PATH;
    }


  public UserBookingServices(User user1 ) throws IOException {
   this.user = user1 ;
      loadUsers();
  }

  public UserBookingServices() throws IOException{
      loadUsers();
  }

  public User getCurrentUser() {
      return this.user;
  }

  public List<User> loadUsers() throws IOException{
        String userPath = getUserFilePath();
        File users = new File(userPath);
        if (!users.exists()) {
            userList = new ArrayList<>();
            return userList;
        }
        try {
            userList = objectMapper.readValue(users, new TypeReference<List<ticket.booking.entities.User>>() {});
            return userList;
        } catch (Exception e) {
            System.out.println("Error loading users: " + e.getMessage());
            userList = new ArrayList<>();
            return userList;
        }
    }

  public Boolean loginUser(){
      Optional<User> foundUser =  userList.stream().filter(user1 -> {
          boolean nameMatch = user1.getName().equalsIgnoreCase(user.getName());
          boolean passwordMatch = UserServicesUtil.checkPassword(user.getPassword(), user1.getHashedPassword());
          return nameMatch && passwordMatch;
      }).findFirst();
      
      if(foundUser.isPresent()) {
          User dbUser = foundUser.get();
          user.setUserId(dbUser.getUserId());
          user.setHashedPassword(dbUser.getHashedPassword());
          user.setTicketBooked(dbUser.getTicketBooked());
          return Boolean.TRUE;
      }
      return Boolean.FALSE;
  }

  public boolean signUp (User user1 ) {
   
      boolean userExists = userList.stream()
              .anyMatch(existingUser -> existingUser.getName().equalsIgnoreCase(user1.getName()));
      
      if(userExists) {
          System.out.println("User with name '" + user1.getName() + "' already exists!");
          return Boolean.FALSE;
      }
      
      try{
          userList.add(user1);
          savaUserListToFile();
          System.out.println("User " + user1.getName() + " registered successfully!");
          return Boolean.TRUE ;
      }catch (IOException ex){
          System.out.println("Error saving user: " + ex.getMessage());
          return Boolean.FALSE ;
      }
  }

  private void  savaUserListToFile() throws IOException {
      String userPath = getUserFilePath();
      File userFiles = new File(userPath);
      
      File parentDir = userFiles.getParentFile();
      if (parentDir != null && !parentDir.exists()) {
          boolean dirsCreated = parentDir.mkdirs();
          if (!dirsCreated) {
              throw new IOException("Failed to create directories: " + parentDir.getAbsolutePath());
          }
      }
      
      objectMapper.writeValue(userFiles,userList);
  }
//json --> Objecr(User) --> Deserialize
//Object(User) --> Json --> seriallize

public void fetchBooking(){
    if(user == null) {
        System.out.println("Please login first to view bookings!");
        return;
    }
    
    Optional<User> userFetched = userList.stream()
            .filter(user1 -> user1.getName().equals(user.getName())&& UserServicesUtil.checkPassword(user.getPassword(),user1.getHashedPassword()))
                    .findFirst();
   if(userFetched.isPresent()){
       User foundUser = userFetched.get();
       if(foundUser.getTicketBooked() == null || foundUser.getTicketBooked().isEmpty()) {
           System.out.println("No bookings found for user: " + foundUser.getName());
       } else {
           System.out.println("Bookings for " + foundUser.getName() + ":");
           foundUser.printTicket();
       }
   } else {
       System.out.println("User not found or invalid credentials!");
   }
}

public Boolean cancelBooking(String ticketId){
     if(ticketId ==null || ticketId.isEmpty()){
         System.out.println("Ticket ID cannot be null or empty");
         return Boolean.FALSE;
     }

     if(user == null) {
         System.out.println("Please login first to cancel bookings");
         return Boolean.FALSE;
     }

     // Find the user in userList and update their tickets
     Optional<User> userInList = userList.stream()
             .filter(u -> u.getName().equals(user.getName()))
             .findFirst();
     
     if(userInList.isPresent()) {
         User foundUser = userInList.get();
         boolean removed = foundUser.getTicketBooked().removeIf(ticket ->
                 ticket.getTicketId().equals(ticketId));
         
         if (removed) {
             try {
                 savaUserListToFile();
                 user.setTicketBooked(foundUser.getTicketBooked());
                 System.out.println("Ticket with ID " + ticketId + " has been canceled.");
                 return Boolean.TRUE;
             } catch (IOException e) {
                 System.out.println("Error saving user data: " + e.getMessage());
                 return Boolean.FALSE;
             }
         } else {
             System.out.println("No ticket found with ID " + ticketId);
             return Boolean.FALSE;
         }
     }
     
     return Boolean.FALSE;
}

    public List<Train> getTrains(String source, String destination){

        try {
            TrainService trainService = new TrainService();
            return trainService.searchTrain(source, destination);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<List<Integer>> fetchSeats(Train train){
      return train.getSeats();
    }

    public Boolean bookTrainSeat(Train train, int row, int seat, String source, String destination) throws IOException {
        TrainService trainService = new TrainService();
        List<List<Integer>> seats = train.getSeats();
        if (row >= 0 && row < seats.size() && seat >= 0 && seat < seats.get(row).size()) {
            if (seats.get(row).get(seat) == 0) {
                seats.get(row).set(seat, 1);
                train.setSeats(seats);
                trainService.addTrain(train);
                
                // Create a ticket for the booking
                String ticketId = UUID.randomUUID().toString();
                Ticket newTicket = new Ticket(ticketId, user.getUserId(), source, destination, new java.util.Date(), train);
                
                // Add ticket to current user
                if(user.getTicketBooked() == null) {
                    user.setTicketBooked(new ArrayList<>());
                }
                user.getTicketBooked().add(newTicket);
                
                Optional<User> userInList = userList.stream()
                        .filter(u -> u.getName().equals(user.getName()))
                        .findFirst();
                        
                if(userInList.isPresent()) {
                    userInList.get().getTicketBooked().add(newTicket);
                    savaUserListToFile();
                }
                
                return true; 
            } else {
                return false; 
            }
        } else {
            return false; 
        }
    }

}

package ticket.booking;

import ticket.booking.entities.User;
import ticket.booking.services.UserBookingServices;
import ticket.booking.util.UserServicesUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;

public class LoginSignupTest {
    public static void main(String[] args) {
        System.out.println("=== Login & Signup Test ===\n");
        
        try {
            UserBookingServices userService = new UserBookingServices();
            System.out.println("✓ UserBookingServices initialized\n");
            
            // Test 1: Try to login with existing user
            System.out.println("--- Test 1: Login with existing user ---");
            User existingUser = new User("Ankit_Kumar", "password123", null, null, null);
            UserBookingServices loginService1 = new UserBookingServices(existingUser);
            
            boolean loginResult1 = loginService1.loginUser();
            System.out.println("Login result for 'Ankit_Kumar': " + loginResult1);
            System.out.println();
            
            // Test 2: Try to login with wrong password
            System.out.println("--- Test 2: Login with wrong password ---");
            User wrongPasswordUser = new User("Ankit_Kumar", "wrongpassword", null, null, null);
            UserBookingServices loginService2 = new UserBookingServices(wrongPasswordUser);
            
            boolean loginResult2 = loginService2.loginUser();
            System.out.println("Login result with wrong password: " + loginResult2);
            System.out.println();
            
            // Test 3: Sign up new user
            System.out.println("--- Test 3: Sign up new user ---");
            String newUsername = "testuser_" + System.currentTimeMillis();
            String newPassword = "testpass123";
            User newUser = new User(newUsername, newPassword, 
                UserServicesUtil.hashedPassword(newPassword), 
                new ArrayList<>(), 
                UUID.randomUUID().toString());
            
            boolean signupResult = userService.signUp(newUser);
            System.out.println("Signup result for '" + newUsername + "': " + signupResult);
            
            // Test 4: Login with the newly created user
            if (signupResult) {
                System.out.println("--- Test 4: Login with newly created user ---");
                User newUserLogin = new User(newUsername, newPassword, null, null, null);
                UserBookingServices loginService3 = new UserBookingServices(newUserLogin);
                
                boolean loginResult3 = loginService3.loginUser();
                System.out.println("Login result for new user: " + loginResult3);
            }
            
            // Test 5: Try to sign up duplicate user
            System.out.println("\n--- Test 5: Try to sign up duplicate user ---");
            User duplicateUser = new User("Ankit_Kumar", "anypassword", 
                UserServicesUtil.hashedPassword("anypassword"), 
                new ArrayList<>(), 
                UUID.randomUUID().toString());
            
            boolean duplicateSignupResult = userService.signUp(duplicateUser);
            System.out.println("Duplicate signup result: " + duplicateSignupResult);
            
            System.out.println("\n=== Test completed ===");
            
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
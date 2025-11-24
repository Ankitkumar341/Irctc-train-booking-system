package ticket.booking;

import ticket.booking.util.UserServicesUtil;

public class PasswordHashGenerator {
    public static void main(String[] args) {
        System.out.println("=== Password Hash Generator ===");
        
        String password = "password123";
        String hashedPassword = UserServicesUtil.hashedPassword(password);
        
        System.out.println("Original password: " + password);
        System.out.println("Generated hash: " + hashedPassword);
        
        // Verify it works
        boolean verificationResult = UserServicesUtil.checkPassword(password, hashedPassword);
        System.out.println("Verification test: " + verificationResult);
        
        // Test against the existing hash
        String existingHash = "$2a$10$abcdefghijklmnopqrstuvwxyz123456789";
        boolean existingVerification = UserServicesUtil.checkPassword(password, existingHash);
        System.out.println("Existing hash verification: " + existingVerification);
    }
}
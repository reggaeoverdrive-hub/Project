import java.util.Scanner;

public class Error {
    public static void main(String[] args) {
        // Scanner reads what the user types in the console
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Movie Registration (Must be over 18+) ---");
        System.out.print("Please enter your age: ");

        // 1. The TRY block: Put code here that might crash
        try {
            int age = scanner.nextInt(); // This crashes if user types letters instead of numbers

            // Check if the age is a negative number
            if (age < 0) {
                System.out.println("Error: Age cant be a negative number!");
            } 
            // Check if the user is too young
            else if (age < 18) {
                System.out.println("Access Denied: You must be 18 and over.");
            } 
            // If everything is fine
            else {
                System.out.println("Success! Access granted you may view the movie.");
            }

        } 
        // 2. The CATCH block: This runs ONLY if the try block crashes
        catch (Exception e) {
            System.out.println("Error: You must enter a whole number, no letters!");
        } 
        // 3. The FINALLY block: This ALWAYS runs, no matter what happens
        finally {
            scanner.close(); // Safely close the scanner resource
            System.out.println("Thank you for using the system.");
        }
    }
}

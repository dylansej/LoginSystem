import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); 

        String correctUsername = "dylan"; 
        String correctPassword = "1234";  

        int maxAttempts = 3;     
        int attempts = 0;        
        boolean loggedIn = false; 

        System.out.println("=== Simple Login System ===");

        while (attempts < maxAttempts && !loggedIn) {

            System.out.print("Username: ");
            String username = input.nextLine(); 

            System.out.print("Password: ");
            String password = input.nextLine(); 

            if (username.equals(correctUsername) && password.equals(correctPassword)) {
                loggedIn = true;
                System.out.println("Login successful! Welcome, " + username + "!");
            } else {
                attempts++;
                int remaining = maxAttempts - attempts;
                System.out.println("Incorrect username or password.");

                if (remaining > 0) {
                    System.out.println("You have " + remaining + " attempt(s) left.\n");
                }
            }
        }

        if (!loggedIn) {
            System.out.println("Too many failed attempts. Access denied.");
        }

        input.close();
    }
}

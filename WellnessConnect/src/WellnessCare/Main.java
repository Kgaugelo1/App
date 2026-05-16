package WellnessCare;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Random;

public class Main {

    // Maps for user credentials and linking usernames to employees
    private static final HashMap<String, String> users = new HashMap<>();
    private static final HashMap<String, Employee> userEmployees = new HashMap<>();

    // Shared input scanner and wellness tracker instance
    private static final Scanner scanner = new Scanner(System.in);
    private static final WellnessTracker tracker = new WellnessTracker();
    private static Random random = new Random();

    public static void main(String[] args) {
        // --- LOCAL STORAGE INITIALIZATION ---
        // Load existing data from file when the app starts
        Map<Integer, Employee> loadedData = DataManager.loadData();
        
        // Safety check to ensure we don't loop through a null object
        if (loadedData != null) {
            for (Employee emp : loadedData.values()) {
                userEmployees.put(emp.getUsername(), emp);
                // Assumes your Employee class has a getPassword() method
                users.put(emp.getUsername(), emp.getPassword()); 
                tracker.addEmployee(emp);
            }
        }
        // ------------------------------------

        while (true) {
            System.out.println("\nWelcome to the Employee Wellness App");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    register();
                    break;
                case "2":
                    login();
                    break;
                case "3":
                    System.out.println("Thank you for using the app!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // User registration method
    private static void register() {
        System.out.print("Enter a username: ");
        String username = scanner.nextLine();

        if (users.containsKey(username)) {
            System.out.println("Username already exists.");
            return;
        }

        System.out.print("Enter your full name: ");
        String name = scanner.nextLine();

        int id = 1000 + random.nextInt(9000);
        System.out.println("Generated Employee ID: " + id);

        System.out.print("Enter a password: ");
        String password = scanner.nextLine();

        users.put(username, password);
        Employee emp = new Employee(name, id, username, password);
        tracker.addEmployee(emp);
        userEmployees.put(username, emp);

        // --- FIXED: Added safety fallback if DataManager returns null ---
        Map<Integer, Employee> currentEmployees = DataManager.loadData();
        if (currentEmployees == null) {
            currentEmployees = new HashMap<>();
        }
        currentEmployees.put(emp.getId(), emp);
        DataManager.saveData(currentEmployees); 
        // ------------------------------------------------------------------

        System.out.println("Registration successful!");
    }

    private static void login() {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();

        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        // Look up the employee from our local tracking map
        Employee emp = userEmployees.get(username);

        if (emp != null && emp.getPassword().equals(password)) {
            System.out.println("✅ Login successful. Welcome " + emp.getName());
            MainApp.showMenu(emp);  
        } else {
            System.out.println("Incorrect username or password.");
        }
    }
}
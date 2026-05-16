package WellnessCare;

import java.util.Scanner;

public class MainApp {
	private static WellnessTracker tracker = new WellnessTracker();
	private static MainApp mainApp = new MainApp();  // ✅ pass tracker here

	 
	 public static void showMenu(Employee emp) {
	       
	        System.out.println("Hello, " + emp.getName() + "! Starting your wellness dashboard...");

	        Scanner scanner = new Scanner(System.in); // Don't close this
	        boolean running = true;

	        System.out.println("=== Employee Wellness App ===");
	        System.out.println("💡 Daily Tip: " + WellnessTips.getRandomTip());

	        while (running) {
	            System.out.println("\n--- Main Menu ---");
	            System.out.println("1. Add Employee");
	            System.out.println("2. Update Mood");
	            System.out.println("3. Add Check-In Note");
	            System.out.println("4. Show All Employees");
	            System.out.println("5. Show Check-In Notes");
	            System.out.println("6. Show Wellness Tip");
	            System.out.println("7. Add Wellness Goal");
	            System.out.println("8. View Wellness Goals");
	            System.out.println("9. Complete a Goal");
	            System.out.println("10. Show Dashboard");
	            System.out.println("11. Exit");
	            System.out.println("12. Add Journal Entry");
	            System.out.println("13. View Journal Entries");
	            System.out.println("14. View Mood History");
	            System.out.println("15. View Most Frequent Mood");
	            System.out.print("Choose an option: ");

	            String input = scanner.nextLine();
	            int choice;
	            try {
	                choice = Integer.parseInt(input);
	            } catch (NumberFormatException e) {
	                System.out.println("Invalid input. Please enter a number.");
	                continue;
	            }

	            switch (choice) {
	            
	            case 1:
	                System.out.print("Enter name: ");
	                String name = scanner.nextLine();
	                System.out.print("Enter ID: ");
	                int id = Integer.parseInt(scanner.nextLine());
	                System.out.print("Enter username: ");
	                String newUsername = scanner.nextLine();
	                System.out.print("Enter password: ");
	                String password = scanner.nextLine();  // ✅ get password input
	                tracker.addEmployee(new Employee(name, id, newUsername, password)); // ✅ now valid
	                break;
	                
	                case 2:
	                    System.out.print("Enter Employee ID: ");
	                    int moodId = Integer.parseInt(scanner.nextLine());
	                    System.out.print("Enter mood (Happy, Stressed, etc.): ");
	                    String mood = scanner.nextLine();
	                    tracker.updateMood(moodId, mood);
	                    break;

	                case 3:
	                    System.out.print("Enter Employee ID: ");
	                    int noteId = Integer.parseInt(scanner.nextLine());
	                    System.out.print("Enter check-in note: ");
	                    String note = scanner.nextLine();
	                    tracker.addCheckInNote(noteId, note);
	                    break;

	                case 4:
	                    tracker.showAllEmployees();
	                    break;

	                case 5:
	                    System.out.print("Enter Employee ID: ");
	                    int checkId = Integer.parseInt(scanner.nextLine());
	                    tracker.showCheckInNotes(checkId);
	                    break;

	                case 6:
	                    System.out.println("💡 Wellness Tip: " + WellnessTips.getRandomTip());
	                    break;

	                case 7:
	                    System.out.print("Enter Employee ID: ");
	                    int gId = Integer.parseInt(scanner.nextLine());
	                    System.out.print("Enter goal description: ");
	                    String goalDesc = scanner.nextLine();
	                    tracker.addGoal(gId, goalDesc);
	                    break;

	                case 8:
	                    System.out.print("Enter Employee ID: ");
	                    int viewId = Integer.parseInt(scanner.nextLine());
	                    tracker.showGoals(viewId);
	                    break;

	                case 9:
	                    System.out.print("Enter Employee ID: ");
	                    int completeId = Integer.parseInt(scanner.nextLine());
	                    tracker.showGoals(completeId);
	                    System.out.print("Enter goal number to mark as complete: ");
	                    int goalIndex = Integer.parseInt(scanner.nextLine()) - 1;
	                    tracker.markGoalCompleted(completeId, goalIndex);
	                    break;

	                case 10:
	                    System.out.print("Enter Employee ID: ");
	                    int dashId = Integer.parseInt(scanner.nextLine());
	                    Employee dashboardEmp = tracker.getEmployee(dashId);
	                    if (dashboardEmp == null) {
	                        System.out.println("Employee not found.");
	                        break;
	                    }
	                    dashboardEmp.showDashboard();
	                    if (!dashboardEmp.hasCheckedInToday()) {
	                        System.out.println("🛎️ You haven’t checked in today. Don’t forget to update your mood or add a note!");
	                    }
	                    System.out.println("📘 You have " + dashboardEmp.getGoalCount() + " wellness goals.");
	                    dashboardEmp.viewMostCommonMood();
	                    break;

	                case 11:
	                	tracker.saveAll();  // ✅ Save all categories
	                    running = false;
	                    System.out.println("Goodbye!");
	                    break;

	                case 12:
	                    System.out.print("Enter Employee ID: ");
	                    int jId = Integer.parseInt(scanner.nextLine());
	                    Employee journalEmp = tracker.getEmployee(jId);
	                    if (journalEmp == null) {
	                        System.out.println("Employee not found.");
	                        break;
	                    }
	                    System.out.println("🧠 Journal Prompt: " + journalEmp.getMoodJournalPrompt());
	                    System.out.print("Write your journal entry: ");
	                    String entry = scanner.nextLine();
	                    tracker.addJournalEntry(jId, entry);
	                    break;

	                case 13:
	                    System.out.print("Enter Employee ID: ");
	                    int viewJId = Integer.parseInt(scanner.nextLine());
	                    tracker.viewJournalEntries(viewJId);
	                    break;

	                case 14:
	                    System.out.print("Enter Employee ID: ");
	                    int mhId = Integer.parseInt(scanner.nextLine());
	                    tracker.viewMoodHistory(mhId);
	                    break;

	                case 15:
	                    System.out.print("Enter Employee ID: ");
	                    int mcId = Integer.parseInt(scanner.nextLine());
	                    tracker.viewMostCommonMood(mcId);
	                    break;

	                default:
	                    System.out.println("Invalid option.");
	            }
	        }
	    }

}

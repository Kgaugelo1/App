package WellnessCare;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

public class WellnessTracker {
	
	 private Map<Integer, Employee> employeeMap = new HashMap<>();
	    private Map<String, Employee> employeeByUsername = new HashMap<>();
	    
	    private Map<Integer, List<String>> journalMap = new HashMap<>();
	    private Map<Integer, List<String>> goalMap = new HashMap<>();
	    private Map<Integer, List<MoodEntry>> moodMap = new HashMap<>();
	    private Map<Integer, List<String>> checkMap = new HashMap<>();


	    // Constructor
	    public WellnessTracker() {
	        // Initialization already done in field declaration
	    }

	    // --- Employee Management ---
	    public void addEmployee(Employee emp) {
	        if (emp != null) {
	            employeeMap.put(emp.getId(), emp);
	            employeeByUsername.put(emp.getUsername(), emp);
	            System.out.println("Employee added: " + emp.getName());
	        } else {
	            System.out.println("Cannot add null employee.");
	        }
	    }

	    public Employee getEmployee(int id) {
	        return employeeMap.get(id);
	    }

	    public Employee getEmployeeByUsername(String username) {
	        return employeeByUsername.get(username);
	    }

	    public void showAllEmployees() {
	        for (Employee emp : employeeMap.values()) {
	            System.out.println(emp);
	        }
	    }

	    // --- Mood Tracking ---
	    public void updateMood(int id, String mood) {
	        Employee emp = employeeMap.get(id);
	        if (emp != null) {
	            emp.setMood(mood);
	            System.out.println("Mood updated for " + emp.getName());
	        } else {
	            System.out.println("Employee not found.");
	        }
	    }

	    public void viewMoodHistory(int id) {
	        Employee emp = employeeMap.get(id);
	        if (emp != null) {
	            emp.viewMoodHistory();
	        } else {
	            System.out.println("Employee not found.");
	        }
	    }

	    public void viewMostCommonMood(int id) {
	        Employee emp = employeeMap.get(id);
	        if (emp != null) {
	            emp.viewMostCommonMood();
	        } else {
	            System.out.println("Employee not found.");
	        }
	    }

	    public void checkDailyReminder(int id) {
	        Employee emp = employeeMap.get(id);
	        if (emp != null && !emp.hasCheckedInToday()) {
	            System.out.println("🛎️ Reminder: You haven’t checked in today!");
	        }
	    }

	    // --- Notes ---
	    public void addCheckInNote(int id, String note) {
	        Employee emp = employeeMap.get(id);
	        if (emp != null) {
	            emp.addCheckInNote(note);
	            System.out.println("Check-in note added for " + emp.getName());
	        } else {
	            System.out.println("Employee not found.");
	        }
	    }

	    public void showCheckInNotes(int id) {
	        Employee emp = employeeMap.get(id);
	        if (emp != null) {
	            System.out.println("Check-in Notes for " + emp.getName() + ":");
	            for (String note : emp.getCheckInNotes()) {
	                System.out.println("- " + note);
	            }
	        } else {
	            System.out.println("Employee not found.");
	        }
	    }

	    // --- Journal Management ---
	    public void addJournalEntry(int id, String entry) {
	        Employee emp = employeeMap.get(id);
	        if (emp != null) {
	            emp.addJournalEntry(entry);
	        } else {
	            System.out.println("Employee not found.");
	        }
	    }

	    public void viewJournalEntries(int id) {
	        Employee emp = employeeMap.get(id);
	        if (emp != null) {
	            emp.viewJournalEntries();
	        } else {
	            System.out.println("Employee not found.");
	        }
	    }

	    // --- Goals ---
	    public void addGoal(int id, String goalDescription) {
	        Employee emp = employeeMap.get(id);
	        if (emp != null) {
	            emp.addGoal(goalDescription);
	        } else {
	            System.out.println("Employee not found.");
	        }
	    }

	    public void showGoals(int id) {
	        Employee emp = employeeMap.get(id);
	        if (emp != null) {
	            emp.showGoals();
	        } else {
	            System.out.println("Employee not found.");
	        }
	    }

	    public void markGoalCompleted(int id, int goalIndex) {
	        Employee emp = employeeMap.get(id);
	        if (emp != null) {
	            emp.markGoalCompleted(goalIndex);
	        } else {
	            System.out.println("Employee not found.");
	        }
	    }

	    // --- Dashboard ---
	    public void showDashboard(int id) {
	        Employee emp = employeeMap.get(id);
	        if (emp != null) {
	            emp.showDashboard();
	        } else {
	            System.out.println("Employee not found.");
	        }
	    }

	    // --- Data Persistence ---
	    public void save() {
	        DataManager.saveData(employeeMap);
	    }
	    
	    public WellnessTracker(Map<Integer, Employee> loadedData) {
	        this.employeeMap = loadedData;
	        this.employeeByUsername = new HashMap<>();
	        for (Employee emp : loadedData.values()) {
	            employeeByUsername.put(emp.getUsername(), emp);
	        }
	}
	    
	    public void saveAll() {
	        DataManager.saveEmployees(employeeMap);

	        Map<Integer, List<String>> journalMap = new HashMap<>();
	        Map<Integer, List<String>> goalMap = new HashMap<>();
	        Map<Integer, List<String>> moodMap = new HashMap<>();
	        Map<Integer, List<String>> checkMap = new HashMap<>();

	        for (Employee emp : employeeMap.values()) {
	            int id = emp.getId();

	            journalMap.put(id, emp.getJournal());
	            goalMap.put(id, emp.showGoals());
	            moodMap.put(id, emp.viewMoodHistory());
	            checkMap.put(id, emp.getCheckInNotes());
	        }
	        DataManager.saveJournals(journalMap);
	        DataManager.saveGoals(goalMap);
	        DataManager.saveMoods(moodMap);
	        DataManager.saveCheckIns(checkMap);
	    }


}

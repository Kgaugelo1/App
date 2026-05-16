package WellnessCare;

import java.io.*;
import java.util.List;
import java.util.Map;

public class DataManager {

    private static final String EMPLOYEE_FILE = "employees.dat";
    private static final String JOURNAL_FILE = "journals.dat";
    private static final String GOAL_FILE = "goals.dat";
    private static final String MOOD_FILE = "moods.dat";
    private static final String CHECKIN_FILE = "checkins.dat";

    // Save map of employees
    public static void saveEmployees(Map<Integer, Employee> employeeMap) {
        saveObject(EMPLOYEE_FILE, employeeMap);
    }

    public static Map<Integer, Employee> loadEmployees() {
        return loadObject(EMPLOYEE_FILE);
    }

    // Save specific category lists
    public static void saveJournals(Map<Integer, List<String>> journals) {
        saveObject(JOURNAL_FILE, journals);
    }

    public static void saveGoals(Map<Integer, List<String>> goals) {
        saveObject(GOAL_FILE, goals);
    }

    public static void saveMoods(Map<Integer, List<String>> moods) {
        saveObject(MOOD_FILE, moods);
    }

    public static void saveCheckIns(Map<Integer, List<String>> checkIns) {
        saveObject(CHECKIN_FILE, checkIns);
    }

    @SuppressWarnings("unchecked")
    public static <T> T loadObject(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            return (T) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println(filePath + " not found, starting fresh.");
            return null;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading " + filePath + ": " + e.getMessage());
            return null;
        }
    }

    private static void saveObject(String filePath, Object obj) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(obj);
            System.out.println("✅ " + filePath + " saved.");
        } catch (IOException e) {
            System.out.println("❌ Error saving " + filePath + ": " + e.getMessage());
        }
    }

	public static void saveData(Map<Integer, Employee> employeeMap) {
		// TODO Auto-generated method stub
		
	}

	public static Map<Integer, Employee> loadData() {
		// TODO Auto-generated method stub
		return null;
	}
}

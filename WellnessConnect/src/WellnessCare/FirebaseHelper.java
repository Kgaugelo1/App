package WellnessCare;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.net.*;
import java.io.*;
import java.util.*;
import com.google.gson.*;

public class FirebaseHelper {

    private static final String FIREBASE_URL = "https://employeewellness-52ade-default-rtdb.firebaseio.com/"; // 🔁 replace with yours

    public static Employee getEmployeeByUsername(String username) {
        try {
            URL url = new URL("https://employeewellness-52ade-default-rtdb.firebaseio.com/" + "/employees.json");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            Gson gson = GsonHelper.getGson(); // Make sure you’re using the LocalDate adapter
            Type mapType = new TypeToken<Map<String, Employee>>(){}.getType();
            Map<String, Employee> employeeMap = gson.fromJson(response.toString(), mapType);

            if (employeeMap == null) {
                return null;
            }

            for (Employee emp : employeeMap.values()) {
                if (emp.getUsername().equals(username)) {
                    return emp;
                }
            }

        } catch (Exception e) {
            System.out.println("❌ Error retrieving employee: " + e.getMessage());
        }

        return null;
    }

    public static void saveEmployee(Employee employee) {
        try {
            URL url = new URL("https://employeewellness-52ade-default-rtdb.firebaseio.com/" + "/employees/" + employee.getId() + ".json");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("PUT");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");

            Gson gson = GsonHelper.getGson();  // Ensure this supports LocalDate
            String json = gson.toJson(employee);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes());
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                System.out.println("✅ Employee saved successfully.");
            } else {
                System.out.println("❌ Failed to save employee. Response code: " + responseCode);
            }

            conn.disconnect();
        } catch (IOException e) {
            System.out.println("❌ Failed to save employee to Firebase: " + e.getMessage());
        }
    }
}


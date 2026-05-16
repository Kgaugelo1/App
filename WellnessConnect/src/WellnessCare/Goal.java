package WellnessCare;

import java.io.Serializable;

public class Goal implements Serializable{
	
private static final long serialVersionUID = 1L;
	
    private String description;
    private boolean completed;

    // Constructor
    public Goal(String description) {
        this.description = description;
        this.completed = false;
    }

    // Mark the goal as completed
    public void markCompleted() {
        this.completed = true;
    }

    // Getter for description
    public String getDescription() {
        return description;
    }

    // Check if goal is completed
    public boolean isCompleted() {
        return completed;
    }

    // String representation
    @Override
    public String toString() {
        return description + (completed ? " ✅" : " ❌");
    }

}

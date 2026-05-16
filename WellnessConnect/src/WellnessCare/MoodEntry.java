package WellnessCare;

import java.time.LocalDate;
import java.io.Serializable;

public class MoodEntry implements Serializable {
	
private static final long serialVersionUID = 1L;
	
    private LocalDate date;
    private String mood;

    // Constructor
    public MoodEntry(LocalDate date, String mood) {
        this.date = date;
        this.mood = mood;
    }

    // Getters
    public LocalDate getDate() {
        return date;
    }

    public String getMood() {
        return mood;
    }

    // String representation
    @Override
    public String toString() {
        return date + " - " + mood;
    }

}

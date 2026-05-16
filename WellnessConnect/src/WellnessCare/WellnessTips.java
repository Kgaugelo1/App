package WellnessCare;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class WellnessTips {
	
	   private static final List<String> tips = Arrays.asList(
	            "Take a short walk during breaks.",
	            "Stay hydrated! Drink water now.",
	            "Stretch your arms and back every hour.",
	            "Practice deep breathing for a minute.",
	            "Take 5 minutes to clear your mind.",
	            "Celebrate small wins today!",
	            "Stand up and move a little.",
	            "Send a kind message to a colleague.",
	            "Listen to music that lifts your mood.",
	            "💧 Stay hydrated! Drink at least 8 glasses of water a day.",
	            "🧘‍♀️ Take a 5-minute mindfulness break during your workday.",
	            "🚶‍♂️ Go for a 10-minute walk during your lunch break.",
	            "🍎 Choose a healthy snack like fruit or nuts instead of chips.",
	            "📴 Reduce screen time after work to rest your eyes and mind.",
	            "😴 Get at least 7-8 hours of sleep for better mental clarity.",
	            "💬 Talk to a coworker or friend—it helps relieve stress.",
	            "🧍‍♂️ Practice good posture to avoid back pain at your desk.",
	            "📓 Start a gratitude journal to improve your mindset.",
	            "🌿 Add a small plant to your workspace to boost mood,",
	            "Reflect on something you're grateful for."
	    );

	    public static String getRandomTip() {
	        Random rand = new Random();
	        return tips.get(rand.nextInt(tips.size()));
	    }

}

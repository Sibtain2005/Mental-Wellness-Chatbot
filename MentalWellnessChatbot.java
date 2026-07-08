import java.util.*;

// ----------------- Chatbot Class -----------------
class Chatbot {
    private Map<String, String> responseMap;  // stores emotion → response
    private List<String> chatHistory;         // stores previous messages

    // Default Constructor
    public Chatbot() {
        responseMap = new HashMap<>();
        chatHistory = new ArrayList<>();
        initializeResponses();
    }

    // Method to fill predefined emotional responses
    private void initializeResponses() {
        responseMap.put("happy", "That's wonderful! Keep smiling and spreading positivity.");
        responseMap.put("sad", "I'm sorry to hear that. Remember, tough times never last but tough people do.");
        responseMap.put("stressed", "Take a deep breath. Try to relax — maybe listen to calming music or meditate.");
        responseMap.put("angry", "It’s okay to feel angry sometimes. Try to step back and calm your thoughts.");
        responseMap.put("thank", "You're welcome! I'm glad I could help.");
        responseMap.put("default", "I'm here for you. Tell me more about how you feel.");
    }

    // Generates reply based on user's message
    public String getResponse(String userMessage) {
        chatHistory.add("You: " + userMessage);
        userMessage = userMessage.toLowerCase();

        String emotion = "default";
        for (String key : responseMap.keySet()) {
            if (userMessage.contains(key)) {
                emotion = key;
                break;
            }
        }

        String reply = responseMap.get(emotion);
        chatHistory.add("Bot: " + reply);
        return reply;
    }

    // Displays chat history
    public void showChatHistory() {
        System.out.println("\n--- Chat History ---");
        for (String line : chatHistory) {
            System.out.println(line);
        }
        System.out.println("--------------------\n");
    }
}

// ----------------- Main Class -----------------
public class MentalWellnessChatbot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Chatbot bot = new Chatbot();

        System.out.println("Welcome to the AI-Driven Chatbot for Mental Wellness");
        System.out.println("Type your feelings or 'exit' to end the chat.\n");

        while (true) {
            System.out.print("You: ");
            String msg = sc.nextLine();

            if (msg.equalsIgnoreCase("exit")) {
                System.out.println("\nThank you for chatting with me. Take care of your mental health!");
                bot.showChatHistory();
                break;
            }

            String reply = bot.getResponse(msg);
            System.out.println("Bot: " + reply);
        }
    }
}

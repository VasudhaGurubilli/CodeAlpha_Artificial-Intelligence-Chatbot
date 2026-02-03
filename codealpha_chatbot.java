import java.util.Scanner;

public class codealpha_chatbot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String userInput;

        System.out.println("ChatBot: Hello! I am your AI Chatbot.");
        System.out.println("ChatBot: Ask me something (type 'bye' to quit)");

        while (true) {

            System.out.print("You: ");
            userInput = sc.nextLine().toLowerCase();
            if (userInput.equals("bye")) {
                System.out.println("ChatBot: Goodbye! Have a nice day.");
                break;
            }
            if (userInput.contains("hello") || userInput.contains("hi")) {
                System.out.println("ChatBot: Hello! How can I help you?");
            } 
            else if (userInput.contains("your name")) {
                System.out.println("ChatBot: I am a Java-based AI Chatbot.");
            } 
            else if (userInput.contains("how are you")) {
                System.out.println("ChatBot: I am doing well. Thank you for asking.");
            } 
            else if (userInput.contains("java")) {
                System.out.println("ChatBot: Java is a popular object-oriented programming language.");
            } 
            else if (userInput.contains("internship")) {
                System.out.println("ChatBot: Internships help you gain real-world experience.");
            } 
            else if (userInput.contains("help me")) {
                System.out.println("ChatBot: I can answer questions about Java, internships, and projects.");
            } 
            else {
                System.out.println("ChatBot: Sorry, I did not understand. Please try again.");
            }
        }

        sc.close();
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class SimpleChatbot extends JFrame implements ActionListener {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private Map<String, String> responses;

    public SimpleChatbot() {
        // Set up the window
        setTitle("Simple Java Chatbot");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Chat display area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        // Input panel (text field + button)
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BorderLayout());

        inputField = new JTextField();
        inputField.addActionListener(this);  // allow Enter key to send message
        inputPanel.add(inputField, BorderLayout.CENTER);

        sendButton = new JButton("Send");
        sendButton.addActionListener(this);
        inputPanel.add(sendButton, BorderLayout.EAST);

        add(inputPanel, BorderLayout.SOUTH);

        // Initialize rule-based responses
        responses = new HashMap<>();
        responses.put("hello", "Hello! How can I help you today?");
        responses.put("hi", "Hi there!");
        responses.put("how are you", "I'm a bot, but I'm doing great!");
        responses.put("what is your name", "I am a Java Chatbot.");
        responses.put("bye", "Goodbye! Have a nice day!");

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String userText = inputField.getText().trim().toLowerCase();
        if (userText.isEmpty()) return;

        chatArea.append("You: " + userText + "\n");
        inputField.setText("");

        String botResponse = getResponse(userText);
        chatArea.append("Bot: " + botResponse + "\n");
    }

    private String getResponse(String input) {
        // Basic rule-based matching
        for (String key : responses.keySet()) {
            if (input.contains(key)) {
                return responses.get(key);
            }
        }
        return "Sorry, I don't understand that.";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SimpleChatbot());
    }
}

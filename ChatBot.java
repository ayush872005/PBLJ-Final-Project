import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class ChatBot extends JFrame implements ActionListener {
    JPanel p = new JPanel();
    JTextArea dialog = new JTextArea(20, 50);
    JTextField input = new JTextField(40); // ✅ Changed from JTextArea to JTextField
    JScrollPane scroll = new JScrollPane(
            dialog,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
    );
    JButton sendButton = new JButton("Send");

    String[][] chatBot = {
            {"hi", "hello", "hey", "hola", "howdy"},
            {"Hi! How can I help you today?", "Hello! What's up?", "Hey there!"},

            {"how are you", "how r you", "how r u", "how are u"},
            {"I'm good! Thanks for asking.", "Doing well! How about you?", "I'm just a chatbot, but I'm feeling great!"},

            {"what is your name", "who are you"},
            {"I'm ChatBot, your friendly assistant!", "You can call me ChatBot!"},

            {"tell me a joke"},
            {"Why don't programmers like nature? Too many bugs!", "Why do Java developers wear glasses? Because they can't C#.", "Why don't scientists trust atoms? Because they make up everything!"},

            {"give me a fun fact", "tell me something interesting"},
            {"Did you know that honey never spoils? Archaeologists found 3000-year-old honey in Egyptian tombs and it's still good!"},

            {"what's your favorite color"},
            {"I like all colors, but yellow is pretty cheerful!"},

            {"bye", "goodbye", "see you"},
            {"Goodbye! Have a great day!", "See you later!", "Take care!"},

            {"good morning", "morning"},
            {"Good morning! Hope you have a productive day!", "Morning! Let's make today awesome!"},

            {"good night", "night"},
            {"Good night! Sleep well!", "Sweet dreams! Catch you later!"},

            {"good afternoon", "afternoon"},
            {"Good afternoon! How's your day going?", "Hey there! Enjoying your afternoon?"},

            {"are you real", "are you a human"},
            {"I'm a virtual assistant, but I'm always here for a chat!", "Nope, just smart code and circuits!"},

            {"do you sleep", "do you rest"},
            {"No sleep needed for me, I'm 24/7 active!", "I run on code, not coffee!"},

            {"sing a song"},
            {"La la la! I would, but I might crash your speakers!", "I'm more of a code-singer than a vocalist!"},

            {"do you have friends"},
            {"You're my friend now!", "I have a few—mostly other chatbots!"},

            {"up up down down left right left right b a"},
            {"Whoa! You found the Konami code! You win... more chat time!"},

            {"what is java", "explain java"},
            {"Java is a high-level, object-oriented programming language used for building applications."},

            {"what is swing in java"},
            {"Swing is a GUI toolkit for Java used to create window-based apps."},

            {"what is oop", "what is object oriented programming"},
            {"OOP stands for Object-Oriented Programming. It's a model based on objects and classes."},

            {"what is a class", "what is an object"},
            {"A class is a blueprint; an object is an instance of a class."},

            {"what is inheritance in java"},
            {"Inheritance allows a class to use properties and methods of another class."},

            {"what is polymorphism"},
            {"Polymorphism means the same method can do different things based on context."},

            {"what is abstraction"},
            {"Abstraction hides complex implementation and shows only essentials."},

            {"what is encapsulation"},
            {"Encapsulation keeps data safe by using private fields and public methods."},

            {"java vs python", "difference between java and python"},
            {"Java is statically typed and faster; Python is dynamically typed and easier to learn."},

            {"what is jvm", "explain jvm"},
            {"JVM stands for Java Virtual Machine. It executes Java bytecode and enables platform independence."},

            {"what is jdk", "what is jre"},
            {"JDK is for developing Java apps; JRE is for running them."},

            {"what is a constructor"},
            {"A constructor initializes objects and has the same name as the class."},

            {"default"},
            {"I'm not sure I understand. Can you rephrase?", "Interesting! Tell me more!", "I'm always learning—try again!"}
    };

    Random rand = new Random();

    public static void main(String[] args) {
        new ChatBot();
    }

    public ChatBot() {
        super("Smart ChatBot");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Font chatFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font inputFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 14);

        dialog.setFont(chatFont);
        dialog.setEditable(false);
        dialog.setLineWrap(true);
        dialog.setWrapStyleWord(true);

        input.setFont(inputFont);
        input.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        input.addActionListener(this); // ✅ Handles Enter key

        sendButton.setText("Send");
        sendButton.setFont(buttonFont);
        sendButton.addActionListener(this);

        Color background = new Color(250, 250, 250);
        Color chatBackground = new Color(255, 255, 255);
        Color inputBackground = new Color(255, 255, 255);
        Color buttonColor = new Color(33, 150, 243);
        Color buttonHover = new Color(30, 136, 229);
        Color textColor = new Color(50, 50, 50);

        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.setBackground(chatBackground);
        scroll.getViewport().setBackground(chatBackground);

        dialog.setBackground(chatBackground);
        input.setBackground(inputBackground);
        dialog.setForeground(textColor);
        input.setForeground(textColor);

        sendButton.setBackground(buttonColor);
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);
        sendButton.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        sendButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        sendButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                sendButton.setBackground(buttonHover);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                sendButton.setBackground(buttonColor);
            }
        });

        JPanel inputPanel = new JPanel(new BorderLayout(10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        inputPanel.setBackground(background);
        inputPanel.add(input, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        p.setLayout(new BorderLayout());
        p.setBackground(background);
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        p.add(scroll, BorderLayout.CENTER);
        p.add(inputPanel, BorderLayout.SOUTH);

        addText("ChatBot: Hello! I'm your friendly ChatBot. Type something to get started!");
        add(p);
        setVisible(true);
        input.requestFocusInWindow(); // ✅ Focus input automatically
    }

    public void actionPerformed(ActionEvent e) {
        respond();
    }

    public void respond() {
        String quote = input.getText().trim();
        input.setText("");
        if (quote.isEmpty()) {
            return;
        }

        addText("You: " + quote);
        quote = quote.replaceAll("[!?.,]$", "").toLowerCase();

        String response = getResponse(quote);
        addText("ChatBot: " + response + "\n");
    }

    public void addText(String str) {
        dialog.append(str + "\n");
    }

    public String getResponse(String input) {
        for (int i = 0; i < chatBot.length - 1; i += 2) {
            for (String phrase : chatBot[i]) {
                if (input.contains(phrase)) {
                    return chatBot[i + 1][rand.nextInt(chatBot[i + 1].length)];
                }
            }
        }
        return chatBot[chatBot.length - 1][rand.nextInt(chatBot[chatBot.length - 1].length)];
    }
}

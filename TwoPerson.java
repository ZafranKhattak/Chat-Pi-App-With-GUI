
// import javax.swing.*;
// import java.awt.*;
// import java.util.ArrayList;

// public class TwoPerson {
   
//     JFrame frame;
//     JPanel chatPanel;
//     JScrollPane scrollPane;
//     JTextField messageField;
//     String personName;
//     ArrayList<TwoPerson> otherPersons;  
//     Color myMessageColor = new Color(0, 122, 255);      
//     Color otherMessageColor = new Color(230, 230, 230);
    
//     // =============== CONSTRUCTOR =========================
//     public TwoPerson(String name, int xPosition, int yPosition) {
//         this.personName = name;
//         this.otherPersons = new ArrayList<>();  
        
//         // ===================== CREATE THE WINDOW ==========================
//         frame = new JFrame(name);  
//         frame.setSize(450, 600);   
//         frame.setLayout(null);     
//         frame.setLocation(xPosition, yPosition); 
//         frame.getContentPane().setBackground(new Color(240, 240, 240)); 
        
//         // ==================== CREATE PANEL FOR MESSAGES =========================
//         chatPanel = new JPanel();  
//         chatPanel.setLayout(new BoxLayout(chatPanel, BoxLayout.Y_AXIS));  
//         chatPanel.setBackground(new Color(240, 240, 240)); 
        
//         // ==================== ADD SCROLL BAR =========================
//         scrollPane = new JScrollPane(chatPanel);  
//         scrollPane.setBounds(20, 20, 400, 460);  
//         scrollPane.setBorder(BorderFactory.createEmptyBorder());  
//         scrollPane.setBackground(new Color(240, 240, 240));
//         scrollPane.getVerticalScrollBar().setUnitIncrement(16);  
//         frame.add(scrollPane);  
        
//         // ==================== PANEL FOR TYPING MESSAGES =======================
//         JPanel chatInputPanel = new JPanel(); 
//         chatInputPanel.setLayout(null);  
//         chatInputPanel.setBackground(Color.WHITE);
//         chatInputPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
//         chatInputPanel.setBounds(20, 490, 400, 60);  // Position at bottom
//         frame.add(chatInputPanel); 
        
//         // ==================== TEXT FIELD WHERE USER TYPES ========================
//         messageField = new JTextField();  
//         messageField.setBounds(10, 15, 290, 30);  
//         messageField.setFont(new Font("Arial", Font.PLAIN, 14));
//         messageField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
//         chatInputPanel.add(messageField); 
        
//         // ==================== SEND BUTTON ================================== 
//         JButton sendButton = new JButton("Send");  
//         sendButton.setBounds(310, 15, 75, 30);  
//         sendButton.setFont(new Font("Arial", Font.BOLD, 12));
//         sendButton.setBackground(new Color(0, 122, 255));  
//         sendButton.setForeground(Color.WHITE);
//         sendButton.setBorder(BorderFactory.createEmptyBorder());
//         chatInputPanel.add(sendButton);  

//         // ==================== WHAT HAPPENS WHEN CLICK SEND ==========================
//         sendButton.addActionListener(e -> sendMessage());  
//         messageField.addActionListener(e -> sendMessage());
        
//         // ==================== SHOW THE WINDOW VISIBLE ==========================
//         frame.setVisible(true);  
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
//     }
    
//     // ==================== METHOD TO ADD OTHER PERSONS ==========================
//     public void addOtherPerson(TwoPerson other) {
//         this.otherPersons.add(other); 
//     }
    
//     // ==================== METHOD TO SHOW MESSAGE BUBBLE ==========================
//     public void addMessageBubble(String message, String sender, boolean isMyMessage) {
//         // Container to hold the message (left or right side)
//         JPanel messageContainer = new JPanel();
//         messageContainer.setLayout(new BoxLayout(messageContainer, BoxLayout.X_AXIS));
//         messageContainer.setBackground(new Color(240, 240, 240));
//         messageContainer.setAlignmentX(Component.RIGHT_ALIGNMENT);
        
//         // Inner panel for message content
//         JPanel bubbleContent = new JPanel();
//         bubbleContent.setLayout(new BoxLayout(bubbleContent, BoxLayout.Y_AXIS));
        
//         // If message from other person, show their name above message
//         if (!isMyMessage) {
//             JLabel nameLabel = new JLabel(sender);  // Show who sent the message
//             nameLabel.setFont(new Font("Arial", Font.BOLD, 11));
//             nameLabel.setForeground(new Color(100, 100, 100));  // Dark grey
//             nameLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
//             bubbleContent.add(nameLabel);  // Add name to bubble
//         }
        
       
//         JPanel messagePanel = new JPanel();
//         messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.X_AXIS));
//         messagePanel.setOpaque(false);  // Make transparent
        
//         // The actual message text
//         JTextArea messageText = new JTextArea(message);
//         messageText.setEditable(false);  // User cannot edit received messages
//         messageText.setLineWrap(true);  // Wrap long messages
//         messageText.setWrapStyleWord(true);  // Wrap at word boundaries
//         messageText.setFont(new Font("Arial", Font.PLAIN, 13));
//         messageText.setOpaque(false);
//         messageText.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
//         messagePanel.add(messageText);
//         bubbleContent.add(messagePanel);
        
//         // The bubble that holds everything
//         JPanel bubble = new JPanel();
//         bubble.setLayout(new BorderLayout());
//         bubble.add(bubbleContent, BorderLayout.CENTER);
        
//         // Set bubble color based on who sent it
//         if (isMyMessage) {
//             bubble.setBackground(myMessageColor);  // Blue for my messages
//         } else {
//             bubble.setBackground(otherMessageColor);  // Grey for others
//         }
        
//         // Add border to make bubble look nice
//         bubble.setBorder(BorderFactory.createCompoundBorder(
//             BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
//             BorderFactory.createEmptyBorder(0, 0, 0, 0)
//         ));

//         // Put bubble on right side for my messages, left side for others
//         if (isMyMessage) {
//             messageContainer.add(Box.createHorizontalGlue());  // Push to right
//             messageContainer.add(bubble);
//         } else {
//             messageContainer.add(bubble);  // Keep on left
//             messageContainer.add(Box.createHorizontalGlue());
//         }
        
//         // Add some space between messages
//         messageContainer.add(Box.createVerticalStrut(4));
        
//         // Add to chat panel
//         chatPanel.add(messageContainer);
//         chatPanel.add(Box.createVerticalStrut(2));
        
//         // Auto scroll to bottom to see newest message
//         SwingUtilities.invokeLater(() -> {
//             JScrollBar vertical = scrollPane.getVerticalScrollBar();
//             vertical.setValue(vertical.getMaximum());  // Scroll to bottom
//         });
        
//         // Refresh the panel
//         chatPanel.revalidate();
//         chatPanel.repaint();
//     }
    
//     // ==================== METHOD TO SEND MESSAGE ==========================
//     public void sendMessage() {
//         String message = messageField.getText().trim();  // Get what user typed and remove spaces
        
//         if (!message.isEmpty()) {  // Only send if not empty
//             // Show my message in my window
//             addMessageBubble(message, personName, true);
            
//             // =============  SEND MESSAGE TO EVERYONE ELSE ==================
//             for (int i = 0; i < otherPersons.size(); i++) {
//                 TwoPerson other = otherPersons.get(i);  // Get each other person
//                 other.receiveMessage(personName, message);  // Send message to them
//             }
            
//             messageField.setText("");  // Clear text field after sending
//         }
//     }
    
//     // ==================== METHOD TO RECEIVE MESSAGE ==========================
//     public void receiveMessage(String fromPerson, String message) {
//         addMessageBubble(message, fromPerson, false);  // Show message in my window
//     }
    
//     // ==================== METHOD TO GET NAME FROM USER ==========================
//     private static String getNameFromUser(int personNumber) {
//         JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
//         JTextField nameField = new JTextField(15);
//         panel.add(new JLabel("Person " + personNumber + " - Enter your name:"));
//         panel.add(nameField);
        
//         int result = JOptionPane.showConfirmDialog(null, panel, "Group Chat - Login", 
//                      JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
//         if (result == JOptionPane.OK_OPTION) {
//             String name = nameField.getText().trim();
//             if (name.isEmpty()) {
//                 return "Person " + personNumber;  // Default name if empty
//             }
//             return name;
//         } else {
//             System.exit(0);  // Exit if user cancels
//             return null;
//         }
//     }
    
//     // ==================== MAIN METHOD - PROGRAM STARTS HERE ==========================
//     public static void main(String[] args) {
//         // Get names for 2 persons
//         String name1 = getNameFromUser(1);
//         String name2 = getNameFromUser(2);
        
//         // Create 2 persons with different window positions using entered names
//         TwoPerson person1 = new TwoPerson(name1, 50, 100);     // Left side
//         TwoPerson person2 = new TwoPerson(name2, 550, 100);   // Right side
        
//         // ============== CONNECT BOTH PERSONS ==========================
//         // Person 1 connects to Person 2
//         person1.addOtherPerson(person2);
        
//         // Person 2 connects to Person 1
//         person2.addOtherPerson(person1);
//     }
// }

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class TwoPerson {
   
    JFrame frame;
    JPanel chatPanel;
    JScrollPane scrollPane;
    JTextField messageField;
    String personName;
    ArrayList<TwoPerson> otherPersons;  
    Color myMessageColor = new Color(0, 122, 255);      
    Color otherMessageColor = new Color(230, 230, 230);
    
    // =============== CONSTRUCTOR =========================
    public TwoPerson(String name, int xPosition, int yPosition) {
        this.personName = name;
        this.otherPersons = new ArrayList<>();  
        
        // ===================== CREATE THE WINDOW ==========================
        frame = new JFrame(name);  
        frame.setSize(450, 600);   
        frame.setLayout(null);     
        frame.setLocation(xPosition, yPosition); 
        frame.getContentPane().setBackground(new Color(240, 240, 240)); 
        
        // ==================== CREATE PANEL FOR MESSAGES =========================
        chatPanel = new JPanel();  
        chatPanel.setLayout(new BoxLayout(chatPanel, BoxLayout.Y_AXIS));  
        chatPanel.setBackground(new Color(240, 240, 240)); 
        
        // ==================== ADD SCROLL BAR =========================
        scrollPane = new JScrollPane(chatPanel);  
        scrollPane.setBounds(20, 20, 400, 460);  
        scrollPane.setBorder(BorderFactory.createEmptyBorder());  
        scrollPane.setBackground(new Color(240, 240, 240));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);  
        frame.add(scrollPane);  
        
        // ==================== PANEL FOR TYPING MESSAGES =======================
        JPanel chatInputPanel = new JPanel(); 
        chatInputPanel.setLayout(null);  
        chatInputPanel.setBackground(Color.WHITE);
        chatInputPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        chatInputPanel.setBounds(20, 490, 400, 60);
        frame.add(chatInputPanel); 
        
        // ==================== TEXT FIELD WHERE USER TYPES ========================
        messageField = new JTextField();  
        messageField.setBounds(10, 15, 290, 30);  
        messageField.setFont(new Font("Arial", Font.PLAIN, 14));
        messageField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        chatInputPanel.add(messageField); 
        
        // ==================== SEND BUTTON ================================== 
        JButton sendButton = new JButton("Send");  
        sendButton.setBounds(310, 15, 75, 30);  
        sendButton.setFont(new Font("Arial", Font.BOLD, 12));
        sendButton.setBackground(new Color(0, 122, 255));  
        sendButton.setForeground(Color.WHITE);
        sendButton.setBorder(BorderFactory.createEmptyBorder());
        chatInputPanel.add(sendButton);  

        // ==================== WHAT HAPPENS WHEN CLICK SEND ==========================
        sendButton.addActionListener(e -> sendMessage());  
        messageField.addActionListener(e -> sendMessage());
        
        // ==================== SHOW THE WINDOW VISIBLE ==========================
        frame.setVisible(true);  
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
    }
    
    // ==================== METHOD TO ADD OTHER PERSONS ==========================
    public void addOtherPerson(TwoPerson other) {
        this.otherPersons.add(other); 
    }
    
    // ==================== METHOD TO SHOW MESSAGE BUBBLE ==========================
    public void addMessageBubble(String message, String sender, boolean isMyMessage) {
        JPanel messageContainer = new JPanel();
        messageContainer.setLayout(new BoxLayout(messageContainer, BoxLayout.X_AXIS));
        messageContainer.setBackground(new Color(240, 240, 240));
        messageContainer.setAlignmentX(Component.RIGHT_ALIGNMENT);
        
        JPanel bubbleContent = new JPanel();
        bubbleContent.setLayout(new BoxLayout(bubbleContent, BoxLayout.Y_AXIS));
        
        if (!isMyMessage) {
            JLabel nameLabel = new JLabel(sender);
            nameLabel.setFont(new Font("Arial", Font.BOLD, 11));
            nameLabel.setForeground(new Color(100, 100, 100));
            nameLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
            bubbleContent.add(nameLabel);
        }
        
        JPanel messagePanel = new JPanel();
        messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.X_AXIS));
        messagePanel.setOpaque(false);
        
        JTextArea messageText = new JTextArea(message);
        messageText.setEditable(false);
        messageText.setLineWrap(true);
        messageText.setWrapStyleWord(true);
        messageText.setFont(new Font("Arial", Font.PLAIN, 13));
        messageText.setOpaque(false);
        messageText.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        messagePanel.add(messageText);
        bubbleContent.add(messagePanel);
        
        JPanel bubble = new JPanel();
        bubble.setLayout(new BorderLayout());
        bubble.add(bubbleContent, BorderLayout.CENTER);
        
        if (isMyMessage) {
            bubble.setBackground(myMessageColor);
        } else {
            bubble.setBackground(otherMessageColor);
        }
        
        bubble.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));

        if (isMyMessage) {
            messageContainer.add(Box.createHorizontalGlue());
            messageContainer.add(bubble);
        } else {
            messageContainer.add(bubble);
            messageContainer.add(Box.createHorizontalGlue());
        }
        
        messageContainer.add(Box.createVerticalStrut(4));
        
        chatPanel.add(messageContainer);
        chatPanel.add(Box.createVerticalStrut(2));
        
        SwingUtilities.invokeLater(() -> {
            JScrollBar vertical = scrollPane.getVerticalScrollBar();
            vertical.setValue(vertical.getMaximum());
        });
        
        chatPanel.revalidate();
        chatPanel.repaint();
    }
    
    // ==================== METHOD TO SEND MESSAGE ==========================
    public void sendMessage() {
        String message = messageField.getText().trim();
        
        if (!message.isEmpty()) {
            addMessageBubble(message, personName, true);
            
            for (int i = 0; i < otherPersons.size(); i++) {
                TwoPerson other = otherPersons.get(i);
                other.receiveMessage(personName, message);
                
                // SAVE TO CHAT HISTORY
                ChatHistory.saveMessage(personName, other.personName, message);
            }
            
            messageField.setText("");
        }
    }
    
    // ==================== METHOD TO RECEIVE MESSAGE ==========================
    public void receiveMessage(String fromPerson, String message) {
        addMessageBubble(message, fromPerson, false);
    }
    
    // ==================== METHOD TO GET NAME FROM USER ==========================
    private static String getNameFromUser(int personNumber) {
        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        JTextField nameField = new JTextField(15);
        panel.add(new JLabel("Person " + personNumber + " - Enter your name:"));
        panel.add(nameField);
        
        int result = JOptionPane.showConfirmDialog(null, panel, "Two Person Chat - Login", 
                     JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                return "Person " + personNumber;
            }
            return name;
        } else {
            System.exit(0);
            return null;
        }
    }
    
    // ==================== MAIN METHOD ==========================
    public static void main(String[] args) {
        String name1 = getNameFromUser(1);
        String name2 = getNameFromUser(2);
        
        TwoPerson person1 = new TwoPerson(name1, 50, 100);
        TwoPerson person2 = new TwoPerson(name2, 550, 100);
        
        person1.addOtherPerson(person2);
        person2.addOtherPerson(person1);
    }
}
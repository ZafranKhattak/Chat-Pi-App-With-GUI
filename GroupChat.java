import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GroupChat {

    JFrame frame;
    JPanel chatPanel;
    JScrollPane scrollPane;
    JTextField messageField;
    String personName;

    ArrayList<GroupChat> groupMembers;

    Color myMessageColor = new Color(0, 122, 255);
    Color otherMessageColor = new Color(230, 230, 230);

    // ================= CONSTRUCTOR =================
    public GroupChat(String name, int x, int y) {
        this.personName = name;
        this.groupMembers = new ArrayList<>();

        frame = new JFrame(name + " (Group)");
        frame.setSize(450, 600);
        frame.setLayout(null);
        frame.setLocation(x, y);
        frame.getContentPane().setBackground(new Color(240, 240, 240));

        // Chat panel
        chatPanel = new JPanel();
        chatPanel.setLayout(new BoxLayout(chatPanel, BoxLayout.Y_AXIS));
        chatPanel.setBackground(new Color(240, 240, 240));

        scrollPane = new JScrollPane(chatPanel);
        scrollPane.setBounds(20, 20, 400, 460);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        frame.add(scrollPane);

        // Input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(null);
        inputPanel.setBounds(20, 490, 400, 60);
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        frame.add(inputPanel);

        messageField = new JTextField();
        messageField.setBounds(10, 15, 290, 30);
        inputPanel.add(messageField);

        JButton sendButton = new JButton("Send");
        sendButton.setBounds(310, 15, 75, 30);
        sendButton.setBackground(new Color(0, 122, 255));
        sendButton.setForeground(Color.WHITE);
        inputPanel.add(sendButton);

        sendButton.addActionListener(e -> sendMessage());
        messageField.addActionListener(e -> sendMessage());

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    // ================= ADD GROUP MEMBER =================
    public void addMember(GroupChat person) {
        groupMembers.add(person);
    }

    // ================= MESSAGE UI =================
    public void addMessageBubble(String msg, String sender, boolean isMine) {

        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.X_AXIS));
        container.setBackground(new Color(240, 240, 240));

        JPanel bubbleContent = new JPanel();
        bubbleContent.setLayout(new BoxLayout(bubbleContent, BoxLayout.Y_AXIS));

        if (!isMine) {
            JLabel nameLabel = new JLabel(sender);
            nameLabel.setFont(new Font("Arial", Font.BOLD, 11));
            bubbleContent.add(nameLabel);
        }

        JTextArea text = new JTextArea(msg);
        text.setEditable(false);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        text.setOpaque(false);
        text.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        bubbleContent.add(text);

        JPanel bubble = new JPanel(new BorderLayout());
        bubble.add(bubbleContent);

        if (isMine) {
            bubble.setBackground(myMessageColor);
            container.add(Box.createHorizontalGlue());
            container.add(bubble);
        } else {
            bubble.setBackground(otherMessageColor);
            container.add(bubble);
            container.add(Box.createHorizontalGlue());
        }

        chatPanel.add(container);
        chatPanel.add(Box.createVerticalStrut(5));

        SwingUtilities.invokeLater(() -> {
            JScrollBar bar = scrollPane.getVerticalScrollBar();
            bar.setValue(bar.getMaximum());
        });

        chatPanel.revalidate();
        chatPanel.repaint();
    }

    // ================= SEND MESSAGE =================
    public void sendMessage() {
        String msg = messageField.getText().trim();

        if (!msg.isEmpty()) {

            addMessageBubble(msg, personName, true);

            for (GroupChat member : groupMembers) {
                member.receiveMessage(personName, msg);
            }

            messageField.setText("");
        }
    }

    // ================= RECEIVE =================
    public void receiveMessage(String sender, String msg) {
        addMessageBubble(msg, sender, false);
    }

    // ================= NAME INPUT =================
    private static String getName(int num) {
        return JOptionPane.showInputDialog("Enter name for Person " + num);
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        String n1 = getName(1);
        String n2 = getName(2);
        String n3 = getName(3);
        String n4 = getName(4);

        GroupChat p1 = new GroupChat(n1, 50, 50);
        GroupChat p2 = new GroupChat(n2, 550, 50);
        GroupChat p3 = new GroupChat(n3, 50, 700);
        GroupChat p4 = new GroupChat(n4, 550, 700);

        // CONNECT EVERYONE TO EVERYONE
        p1.addMember(p2); p1.addMember(p3); p1.addMember(p4);
        p2.addMember(p1); p2.addMember(p3); p2.addMember(p4);
        p3.addMember(p1); p3.addMember(p2); p3.addMember(p4);
        p4.addMember(p1); p4.addMember(p2); p4.addMember(p3);
    }
}
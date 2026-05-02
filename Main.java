import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class Main extends JFrame {
    public static void main(String args[]) {

        // ======== FRAME WINDOW SHOW ================
        JFrame frame = new JFrame("CHAT PI APP");
        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.BLACK);

        // ========== WELCOME TO CHAT PI LABEL ==========
        JLabel label = new JLabel("WELCOME TO CHAT PI");
        label.setBounds(570, 60, 250, 30);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(Color.WHITE);
        frame.add(label);

        // ========== PANEL CONTROL ==========
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(480, 100, 400, 450);
        panel.setBackground(Color.red);
        frame.add(panel);

        // ========== TWO PERSON BUTTON =================
        JButton personButton = new JButton("Person Chat");
        personButton.setBounds(100, 30, 200, 45);
        personButton.setBackground(new Color(0, 122, 255));
        personButton.setForeground(Color.WHITE);
        personButton.setFont(new Font("ARIAL", Font.BOLD, 14));
        personButton.setFocusPainted(false);

        // ========== GROUP CHAT BUTTON =================
        JButton grButton = new JButton("Group Chat");
        grButton.setBounds(100, 90, 200, 45);
        grButton.setBackground(new Color(0, 122, 255));
        grButton.setForeground(Color.WHITE);
        grButton.setFont(new Font("ARIAL", Font.BOLD, 14));

        // ========== CHAT HISTORY BUTTON FOR TWO PERSON =================
        JButton chatHistoryButton = new JButton("Person History");
        chatHistoryButton.setBounds(100, 150, 200, 45);
        chatHistoryButton.setBackground(new Color(0, 122, 255));
        chatHistoryButton.setForeground(Color.WHITE);
        chatHistoryButton.setFont(new Font("ARIAL", Font.BOLD, 14));

        // ========== GROUP CHAT HISTORY BUTTON ==========================
        JButton grpHistoryButton = new JButton("Group Chat History");
        grpHistoryButton.setBounds(100, 210, 200, 45);
        grpHistoryButton.setBackground(new Color(0, 122, 255));
        grpHistoryButton.setForeground(Color.WHITE);
        grpHistoryButton.setFont(new Font("ARIAL", Font.BOLD, 14));

        // ========== ABOUT INFO BUTTON ===================
        JButton infoButton = new JButton("About Info");
        infoButton.setBounds(100, 270, 200, 45);
        infoButton.setBackground(new Color(0, 122, 255));
        infoButton.setForeground(Color.WHITE);
        infoButton.setFont(new Font("ARIAL", Font.BOLD, 14));

        // ========== LOGOUT BUTTON =======================
        JButton logoutButton = new JButton("Log Out");
        logoutButton.setBounds(100, 330, 200, 45);
        logoutButton.setBackground(new Color(0, 122, 255));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFont(new Font("ARIAL", Font.BOLD, 14));

        panel.add(personButton);
        panel.add(grButton);
        panel.add(chatHistoryButton);
        panel.add(grpHistoryButton);
        panel.add(infoButton);
        panel.add(logoutButton);

        // ==================== TWO PERSON CHAT ACTION ===================
        personButton.addActionListener(e -> {
            String name1 = JOptionPane.showInputDialog(frame, "Enter name for Person 1:");
            String name2 = JOptionPane.showInputDialog(frame, "Enter name for Person 2:");

            if (!name1.isEmpty() && !name2.isEmpty()) {
                TwoPerson p1 = new TwoPerson(name1, 50, 100);
                TwoPerson p2 = new TwoPerson(name2, 550, 100);
                p1.addOtherPerson(p2);
                p2.addOtherPerson(p1);
            } else {
                JOptionPane.showMessageDialog(null, "Names cannot be empty!");
            }
        });

        // ==================== GROUP CHAT ACTION ===================
        grButton.addActionListener(e -> {
            String n1 = JOptionPane.showInputDialog(frame, "Enter name 1:");
            String n2 = JOptionPane.showInputDialog(frame, "Enter name 2:");
            String n3 = JOptionPane.showInputDialog(frame, "Enter name 3:");
            String n4 = JOptionPane.showInputDialog(frame, "Enter name 4:");

            if (
                !n1.isEmpty() && !n2.isEmpty() && 
                !n3.isEmpty() && !n4.isEmpty()) {
                
                GroupChat p1 = new GroupChat(n1, 50, 50);
                GroupChat p2 = new GroupChat(n2, 520, 50);
                GroupChat p3 = new GroupChat(n3, 50, 670);
                GroupChat p4 = new GroupChat(n4, 520, 670);
                
                p1.addMember(p2);
                p1.addMember(p3);
                p1.addMember(p4);

                p2.addMember(p1);
                p2.addMember(p3);
                p2.addMember(p4);

                p3.addMember(p1);
                p3.addMember(p2);
                p3.addMember(p4);

                p4.addMember(p1);
                p4.addMember(p2);
                p4.addMember(p3);
            } else {
                JOptionPane.showMessageDialog(null, "All names must be filled!");
            }
        });

        // ==================== CHAT HISTORY TWO PERSON ===================
        chatHistoryButton.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> {
                ChatHistory.main(new String[] {});
            });
        });

        // ==================== GROUP CHAT HISTORY ACTION ===================
        grpHistoryButton.addActionListener(e -> {
            
            SwingUtilities.invokeLater(() -> new GroupChatHistory.GroupChatHistoryGUI());
        });

        // ==================== ABOUT INFO ACTION ===================
        infoButton.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> {
                Info.main(new String[] {});
            });
        });

        // ==================== LOGOUT ACTION ===================
        logoutButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(frame, "Are you sure you want to logout?",
                    "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.out.println("Logout Successfully");
                frame.dispose();
                System.exit(0);
            }
        });

        // ========== VISIBLE AND CLOSE ON CLICK ==========
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
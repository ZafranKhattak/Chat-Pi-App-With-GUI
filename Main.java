import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import javax.swing.*;

public class Main extends JFrame {
    public static void main(String args[]) {

        // ======== FRAME WINDOW SHOW ================
        JFrame frame = new JFrame("Main Window");
        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.BLACK);

        // ========== WELOCME TO CHAT PI LABEL ==========
        JLabel label = new JLabel("WELCOME TO CHAT PI");
        label.setBounds(120, 10, 250, 30);
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setForeground(Color.BLACK);
        frame.add(label);

        // ========== PANEL FOR SETTING ANOTHER ==========
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(500, 100, 400, 500);
        panel.setBackground(Color.RED);
        panel.add(label);
        frame.add(panel);

        // ==========TWO PERSON BUTTON ====================
        JButton personButton = new JButton("Two Person");
        personButton.setBounds(120, 100, 180, 30);
        personButton.setBackground(Color.WHITE);
        personButton.setForeground(Color.BLACK);
        personButton.setFont(new Font("ARIAL", Font.BOLD, 15));

        // =============== Event Handling ===================

        // ================== TWO PERSON ====================
        personButton.addActionListener(e -> {
            String name1 = JOptionPane.showInputDialog("Enter name for Person 1:");
            String name2 = JOptionPane.showInputDialog("Enter name for Person 2:");

            TwoPerson p1 = new TwoPerson(name1, 50, 100);
            TwoPerson p2 = new TwoPerson(name2, 550, 100);

            p1.addOtherPerson(p2);
            p2.addOtherPerson(p1);
        });
        // ========== GROUP CHAT BUTTON =================
        JButton grButton = new JButton("Group Chat");
        grButton.setBounds(120, 160, 180, 30);
        grButton.setBackground(Color.WHITE);
        grButton.setForeground(Color.BLACK);
        grButton.setFont(new Font("ARIAL", Font.BOLD, 15));

        panel.add(personButton);
        panel.add(grButton);

        // ==================== GROUP CHATTING ===================

        grButton.addActionListener(e -> {
            String n1 = JOptionPane.showInputDialog("Enter name 1:");
            String n2 = JOptionPane.showInputDialog("Enter name 2:");
            String n3 = JOptionPane.showInputDialog("Enter name 3:");
            String n4 = JOptionPane.showInputDialog("Enter name 4:");

            GroupChat p1 = new GroupChat(n1, 50, 50);
            GroupChat p2 = new GroupChat(n2, 520, 50);
            GroupChat p3 = new GroupChat(n3, 50, 670);
            GroupChat p4 = new GroupChat(n4, 520, 670);

            p1.addOtherPerson(p2);
            p1.addOtherPerson(p3);
            p1.addOtherPerson(p4);
            p2.addOtherPerson(p1);
            p2.addOtherPerson(p3);
            p2.addOtherPerson(p4);
            p3.addOtherPerson(p1);
            p3.addOtherPerson(p2);
            p3.addOtherPerson(p4);
            p4.addOtherPerson(p1);
            p4.addOtherPerson(p2);
            p4.addOtherPerson(p3);
        });

          // ================= CHAT HISTORY =================

        // ================ TWO PERSON CHAT HISTORY ===============

        JButton chatHistory = new JButton("Chat History");
        chatHistory.setLayout(null);
        chatHistory.setBounds(120 , 220 , 180 , 30);
        chatHistory.setBackground(Color.WHITE);
        chatHistory.setForeground(Color.BLACK);
        chatHistory.setFont(new Font("Arial" , Font.BOLD , 15));
        chatHistory.addActionListener(e ->
            {
                System.out.println("Chat Button Clicked");
                JOptionPane.showMessageDialog(frame , "Data Save");
            }
        );
        panel.add(chatHistory);
        frame.add(panel);

        // ================== GROUP CHAT HISTORY ==================

        JButton grpHistory = new JButton("Group History");
        grpHistory.setLayout(null);
        grpHistory.setBounds(120 , 280 , 180 , 30);
        grpHistory.setBackground(Color.WHITE);
        grpHistory.setForeground(Color.BLACK);
        grpHistory.setFont(new Font("Arial" , Font.BOLD , 15));

        grpHistory.addActionListener(e ->
            {
                System.out.println("Group Button Clicked");
                JOptionPane.showMessageDialog(frame , "Data Saved");
            }
        );
        panel.add(grpHistory);
        frame.add(panel);

        // ================== ABOUT INFO HIMSELF ===================

        JButton info = new JButton("About Info");
        info.setLayout(null);
        info.setBounds(120 , 340 , 180 , 30);
        info.setBackground(Color.WHITE);
        info.setForeground(Color.BLACK);
        info.setFont(new Font("Arial" , Font.BOLD , 15));

        info.addActionListener(e -> {
        
             Info.main(new String[]{});
        
        });
    
        panel.add(info);
        frame.add(panel);

        // =================== LOGOUT ===============================

        JButton log = new JButton("Log Out");
        log.setLayout(null);
        log.setBounds(120 , 400 , 180 , 30);
        log.setBackground(Color.WHITE);
        log.setForeground(Color.BLACK);
        log.setFont(new Font("Arial" , Font.BOLD , 15));

        panel.add(log);
        frame.add(panel);
        // ========== VISIBLE AND CLOSE ON CLICK ==========
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
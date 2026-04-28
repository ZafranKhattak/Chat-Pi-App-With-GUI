import javax.swing.*;
import java.awt.*;

public class Info {
    public static void main(String[] args) {

        // ================= WINDOW OPEN =================
        JFrame frame = new JFrame("About Info");
        frame.getContentPane().setBackground(Color.BLACK);
        frame.setForeground(Color.WHITE);
        frame.setSize(400, 400);
        frame.setLayout(null);

        // ============== WELCOME TO INFOR SECTION ===============

        JLabel label = new JLabel("WELCOME TO INFO SECTION");
        label.setBounds(20, 10, 250, 30);
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setForeground(Color.BLACK);
        frame.add(label);
        // ================= MAIN PANEL =================
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(450, 100, 480, 450);
        panel.setBackground(Color.WHITE);
        panel.setForeground(Color.BLACK);
        frame.add(panel);

        // ================= NAME FIELD =================
        JLabel nameLabel = new JLabel("Enter Name:");
        nameLabel.setForeground(Color.black);
        nameLabel.setFont(new Font("Arail", Font.ITALIC, 15));
        nameLabel.setBounds(20, 80, 120, 30);
        panel.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(220, 80, 200, 30);
        panel.add(nameField);

        // ================= MOBILE NUMBER FIELD =================
        JLabel mobileLabel = new JLabel("Mobile Number:");
        mobileLabel.setBounds(20, 130, 120, 30);
        mobileLabel.setFont(new Font("Arial", Font.ITALIC, 15));
        panel.add(mobileLabel);

        JTextField mobileField = new JTextField();
        mobileField.setBounds(220, 130, 200, 30);
        panel.add(mobileField);

        // ================= BIOGRAPHY FIELD =================
        JLabel bioLabel = new JLabel("Biography:");
        bioLabel.setBounds(20, 180, 120, 30);
        bioLabel.setFont(new Font("Arial", Font.ITALIC, 15));
        panel.add(bioLabel);

        JTextArea bioArea = new JTextArea();
        bioArea.setLineWrap(true);
        bioArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(bioArea);
        scrollPane.setBounds(220, 180, 200, 100);
        panel.add(scrollPane);

        // =========== BUTTON FOR SAVE INFORMATION ==============
        JButton button = new JButton("Save");
        button.setBounds(200, 400, 100, 40);
        button.setBackground(Color.MAGENTA);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(button); // Added button to panel instead of frame

        // =========== BUTTON ACTION - DISPLAY INFO ==============
        button.addActionListener(e -> {
            // Get values from fields
            String name = nameField.getText();
            String mobile = mobileField.getText();
            String bio = bioArea.getText();

           // ============= JOPTIONPANE FULL VIEW INFOR =========================== 
            String message = "===== YOUR INFORMATION =====\n\n" +
                    "Name: " + (name.isEmpty() ? "Not provided" : name) + "\n\n" +
                    "Mobile Number: " + (mobile.isEmpty() ? "Not provided" : mobile) + "\n\n" +
                    "Biography:\n" + (bio.isEmpty() ? "Not provided" : bio);

            JOptionPane.showMessageDialog(frame, message, "Information Saved", JOptionPane.INFORMATION_MESSAGE);

        });

        // ============== WINDOW EXIT AND VISIBLE ==================
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

    }
}
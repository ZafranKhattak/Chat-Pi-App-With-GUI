import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.io.*;


public class GroupChatHistory {

    private static Map<String, List<GroupMessage>> groupDatabase = new HashMap<>();

    // ================= MESSAGE CLASS =================
    static class GroupMessage {
        String sender;
        String message;

        GroupMessage(String sender, String message) {
            this.sender = sender;
            this.message = message;
        }

        String getDisplayMessage() {
            return sender + ": " + message;
        }
    }

    // ================= SAVE MESSAGE =================
    public static void saveMessage(String groupName, String sender, String message) {
        GroupMessage msg = new GroupMessage(sender, message);

        groupDatabase.computeIfAbsent(groupName, k -> new ArrayList<>()).add(msg);
    }

    // ================= GET GROUP HISTORY =================
    public static List<GroupMessage> getGroupHistory(String groupName) {
        return groupDatabase.getOrDefault(groupName, new ArrayList<>());
    }

    // ================= GET ALL GROUPS =================
    public static Set<String> getAllGroups() {
        return groupDatabase.keySet();
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        // Demo Data
        saveMessage("Friends Group", "Ali", "Hello");
        saveMessage("Friends Group", "Ahmed", "Hi");
        saveMessage("Friends Group", "Sara", "Kaise ho?");
        saveMessage("Friends Group", "Hamza", "Theek hoon");

        SwingUtilities.invokeLater(() -> new GroupChatHistoryGUI());
    }

    // ================= GUI CLASS =================
    static class GroupChatHistoryGUI extends JFrame {

        JTextField searchField;
        JButton searchButton;

        JTable table;
        DefaultTableModel model;

        JTextArea area;

        JComboBox<String> groupCombo;
        JButton viewButton;

        GroupChatHistoryGUI() {

            setTitle("Group Chat History");
            setSize(800, 600);
            setLayout(new BorderLayout());
            setLocationRelativeTo(null);

            getContentPane().setBackground(new Color(240, 240, 240));

            JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
            mainPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
            mainPanel.setBackground(new Color(240,240,240));

            mainPanel.add(createSearchPanel(), BorderLayout.NORTH);

            JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
            split.setResizeWeight(0.4);

            split.setLeftComponent(createLeftPanel());
            split.setRightComponent(createRightPanel());

            mainPanel.add(split, BorderLayout.CENTER);
            mainPanel.add(createBottomPanel(), BorderLayout.SOUTH);

            add(mainPanel);

            setVisible(true);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            showAllGroups();
        }

        // ================= SEARCH PANEL =================
        JPanel createSearchPanel() {

            JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            panel.setBackground(new Color(240,240,240));
            panel.setBorder(BorderFactory.createTitledBorder("Search Group"));

            searchField = new JTextField(20);

            searchButton = new JButton("Search");
            searchButton.setBackground(new Color(0,122,255));
            searchButton.setForeground(Color.WHITE);

            panel.add(new JLabel("Search by name:"));
            panel.add(searchField);
            panel.add(searchButton);

            searchButton.addActionListener(e -> searchGroup());
            searchField.addActionListener(e -> searchGroup());

            return panel;
        }

        // ================= LEFT PANEL =================
        JPanel createLeftPanel() {

            JPanel panel = new JPanel(new BorderLayout());
            panel.setBorder(BorderFactory.createTitledBorder("Search Results"));

            model = new DefaultTableModel(new String[]{"Group Name"},0);
            table = new JTable(model);

            JScrollPane scroll = new JScrollPane(table);
            panel.add(scroll, BorderLayout.CENTER);

            table.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent evt) {

                    if(evt.getClickCount()==2) {

                        int row = table.getSelectedRow();

                        if(row!=-1) {
                            String group =
                                    (String) model.getValueAt(row,0);

                            loadHistory(group);
                            groupCombo.setSelectedItem(group);
                        }
                    }
                }
            });

            return panel;
        }

        // ================= RIGHT PANEL =================
        JPanel createRightPanel() {

            JPanel panel = new JPanel(new BorderLayout());
            panel.setBorder(BorderFactory.createTitledBorder("Chat History"));

            area = new JTextArea();
            area.setEditable(false);
            area.setFont(new Font("Arial",Font.PLAIN,13));

            JScrollPane scroll = new JScrollPane(area);

            panel.add(scroll, BorderLayout.CENTER);

            return panel;
        }

        // ================= BOTTOM PANEL =================
        JPanel createBottomPanel() {

            JPanel panel =
                    new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));

            panel.setBackground(new Color(240,240,240));
            panel.setBorder(
                    BorderFactory.createTitledBorder("Select Group"));

            groupCombo = new JComboBox<>();

            groupCombo.addItem("Select Group");

            for(String g : getAllGroups()) {
                groupCombo.addItem(g);
            }

            groupCombo.setPreferredSize(new Dimension(180,30));

            viewButton = new JButton("View Chat History");
            viewButton.setBackground(new Color(0,122,255));
            viewButton.setForeground(Color.WHITE);

            panel.add(new JLabel("Group:"));
            panel.add(groupCombo);
            panel.add(viewButton);

            viewButton.addActionListener(e -> {

                String group =
                        (String) groupCombo.getSelectedItem();

                if(group.equals("Select Group")) {
                    JOptionPane.showMessageDialog(this,
                            "Please select group!");
                    return;
                }

                loadHistory(group);
            });

            return panel;
        }

        // ================= SEARCH =================
        void searchGroup() {

            String text =
                    searchField.getText().trim().toLowerCase();

            model.setRowCount(0);

            if(text.isEmpty()) {
                showAllGroups();
                return;
            }

            for(String group : getAllGroups()) {

                if(group.toLowerCase().contains(text)) {
                    model.addRow(new Object[]{group});
                }
            }
        }

        // ================= SHOW ALL =================
        void showAllGroups() {

            model.setRowCount(0);

            for(String group : getAllGroups()) {
                model.addRow(new Object[]{group});
            }
        }

        // ================= LOAD HISTORY =================
        void loadHistory(String groupName) {

            List<GroupMessage> list =
                    getGroupHistory(groupName);

            if(list.isEmpty()) {
                area.setText("No chat history found.");
                return;
            }

            StringBuilder sb = new StringBuilder();

            sb.append("=========== GROUP CHAT HISTORY ===========\n\n");
            sb.append("Group Name: ").append(groupName).append("\n");
            sb.append("=========================================\n\n");

            for(GroupMessage msg : list) {
                sb.append(msg.getDisplayMessage()).append("\n");
            }

            area.setText(sb.toString());
            area.setCaretPosition(0);
        }
    }
}
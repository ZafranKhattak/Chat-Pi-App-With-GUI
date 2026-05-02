import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.io.*;

public class ChatHistory {

    private static Map<String, List<ChatMessage>> chatDatabase = new HashMap<>();
    private static final String DATA_FILE = "chat_history.dat";

    // Message class to store individual chat messages
    static class ChatMessage implements Serializable {
        String sender;
        String receiver;
        String message;

        ChatMessage(String sender, String receiver, String message) {
            this.sender = sender;
            this.receiver = receiver;
            this.message = message;
        }

        String getDisplayMessage() {
            return sender + ": " + message;
        }
    }

    // Save message to permanent storage
    public static void saveMessage(String sender, String receiver, String message) {
        ChatMessage chatMsg = new ChatMessage(sender, receiver, message);

        String key1 = sender + ":" + receiver;
        String key2 = receiver + ":" + sender;

        // Save under both keys for easier retrieval
        chatDatabase.computeIfAbsent(key1, k -> new ArrayList<>()).add(chatMsg);
        chatDatabase.computeIfAbsent(key2, k -> new ArrayList<>()).add(chatMsg);

        // Save to file after each message
        saveToFile();
    }

    // Save chat database to file
    private static void saveToFile() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {

            oos.writeObject(chatDatabase);

        } catch (IOException e) {
            System.err.println("Error saving chat history: " + e.getMessage());
        }
    }

    // Load chat database from file
    @SuppressWarnings("unchecked")
    private static void loadFromFile() {

        File file = new File(DATA_FILE);

        if (file.exists()) {

            try (ObjectInputStream ois =
                         new ObjectInputStream(new FileInputStream(file))) {

                chatDatabase =
                        (Map<String, List<ChatMessage>>) ois.readObject();

            } catch (IOException | ClassNotFoundException e) {

                System.err.println("Error loading chat history: " + e.getMessage());
                chatDatabase = new HashMap<>();
            }
        }
    }

    // Get chat history between two persons
    public static List<ChatMessage> getChatHistory(String person1, String person2) {
        String key = person1 + ":" + person2;
        return chatDatabase.getOrDefault(key, new ArrayList<>());
    }

    // Get all unique chat participants
    public static Set<String> getAllParticipants() {

        Set<String> participants = new HashSet<>();

        for (String key : chatDatabase.keySet()) {

            String[] names = key.split(":");

            participants.add(names[0]);
            participants.add(names[1]);
        }

        return participants;
    }

    // Main GUI for Chat History
    public static void main(String[] args) {

        loadFromFile(); // Load existing chat history

        SwingUtilities.invokeLater(() -> new ChatHistoryGUI());
    }

    // GUI Class
    static class ChatHistoryGUI extends JFrame {

        private JComboBox<String> person1Combo;
        private JComboBox<String> person2Combo;

        private JTextArea chatArea;

        private DefaultTableModel tableModel;
        private JTable searchTable;

        private JTextField searchField;
        private JButton searchButton;
        private JButton viewHistoryButton;

        ChatHistoryGUI() {

            setTitle("Chat History Viewer");
            setSize(800, 600);
            setLayout(new BorderLayout());
            setLocationRelativeTo(null);

            getContentPane().setBackground(new Color(240, 240, 240));

            // Main Panel
            JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
            mainPanel.setBorder(
                    BorderFactory.createEmptyBorder(10, 10, 10, 10));
            mainPanel.setBackground(new Color(240, 240, 240));

            // Top Search Panel
            JPanel searchPanel = createSearchPanel();
            mainPanel.add(searchPanel, BorderLayout.NORTH);

            // Center Split Pane
            JSplitPane splitPane =
                    new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);

            splitPane.setResizeWeight(0.4);
            splitPane.setBorder(BorderFactory.createEmptyBorder());

            JPanel leftPanel = createLeftPanel();
            JPanel rightPanel = createRightPanel();

            splitPane.setLeftComponent(leftPanel);
            splitPane.setRightComponent(rightPanel);

            mainPanel.add(splitPane, BorderLayout.CENTER);

            // Bottom Selection Panel
            JPanel bottomPanel = createBottomPanel();
            mainPanel.add(bottomPanel, BorderLayout.SOUTH);

            add(mainPanel);

            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setVisible(true);
        }

        // ================= SEARCH PANEL =================
        private JPanel createSearchPanel() {

            JPanel panel =
                    new JPanel(new FlowLayout(FlowLayout.LEFT));

            panel.setBackground(new Color(240, 240, 240));
            panel.setBorder(
                    BorderFactory.createTitledBorder("Search Chats"));

            searchField = new JTextField(20);

            searchButton = new JButton("Search");
            searchButton.setBackground(new Color(0, 122, 255));
            searchButton.setForeground(Color.WHITE);

            panel.add(new JLabel("Search by name:"));
            panel.add(searchField);
            panel.add(searchButton);

            searchButton.addActionListener(e -> searchChats());
            searchField.addActionListener(e -> searchChats());

            return panel;
        }

        // ================= LEFT PANEL =================
        private JPanel createLeftPanel() {

            JPanel panel = new JPanel(new BorderLayout());

            panel.setBorder(
                    BorderFactory.createTitledBorder("Search Results"));

            String[] cols = {"Person 1", "Person 2"};

            tableModel = new DefaultTableModel(cols, 0);
            searchTable = new JTable(tableModel);

            JScrollPane scroll = new JScrollPane(searchTable);
            panel.add(scroll, BorderLayout.CENTER);

            searchTable.addMouseListener(
                    new java.awt.event.MouseAdapter() {

                        public void mouseClicked(
                                java.awt.event.MouseEvent evt) {

                            if (evt.getClickCount() == 2) {

                                int row = searchTable.getSelectedRow();

                                if (row != -1) {

                                    String p1 =
                                            (String) tableModel.getValueAt(row, 0);

                                    String p2 =
                                            (String) tableModel.getValueAt(row, 1);

                                    loadChatBetween(p1, p2);

                                    person1Combo.setSelectedItem(p1);
                                    person2Combo.setSelectedItem(p2);
                                }
                            }
                        }
                    });

            return panel;
        }

        // ================= RIGHT PANEL =================
        private JPanel createRightPanel() {

            JPanel panel = new JPanel(new BorderLayout());

            panel.setBorder(
                    BorderFactory.createTitledBorder("Chat History"));

            chatArea = new JTextArea();
            chatArea.setEditable(false);

            JScrollPane scroll = new JScrollPane(chatArea);
            panel.add(scroll, BorderLayout.CENTER);

            return panel;
        }

        // ================= BOTTOM PANEL =================
        private JPanel createBottomPanel() {

            JPanel panel =
                    new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

            panel.setBorder(
                    BorderFactory.createTitledBorder("Select Two Persons"));

            Set<String> participants = getAllParticipants();

            DefaultComboBoxModel<String> model1 =
                    new DefaultComboBoxModel<>();

            DefaultComboBoxModel<String> model2 =
                    new DefaultComboBoxModel<>();

            model1.addElement("Select Person");
            model2.addElement("Select Person");

            for (String p : participants) {
                model1.addElement(p);
                model2.addElement(p);
            }

            person1Combo = new JComboBox<>(model1);
            person2Combo = new JComboBox<>(model2);

            viewHistoryButton = new JButton("View Chat History");

            panel.add(new JLabel("Person 1:"));
            panel.add(person1Combo);

            panel.add(new JLabel("Person 2:"));
            panel.add(person2Combo);

            panel.add(viewHistoryButton);

            viewHistoryButton.addActionListener(
                    e -> viewSelectedChat());

            return panel;
        }

        // ================= SEARCH =================
        private void searchChats() {

            String search =
                    searchField.getText().trim().toLowerCase();

            tableModel.setRowCount(0);

            if (search.isEmpty()) {
                showAllChats();
                return;
            }

            Set<String> done = new HashSet<>();

            for (Map.Entry<String, List<ChatMessage>> entry :
                    chatDatabase.entrySet()) {

                String key = entry.getKey();

                if (done.contains(key)) continue;

                String[] names = key.split(":");

                if (names.length >= 2) {

                    String p1 = names[0];
                    String p2 = names[1];

                    if (p1.toLowerCase().contains(search) ||
                            p2.toLowerCase().contains(search)) {

                        if (!done.contains(p2 + ":" + p1)) {

                            tableModel.addRow(
                                    new Object[]{p1, p2});

                            done.add(key);
                        }
                    }
                }
            }
        }

        // ================= SHOW ALL =================
        private void showAllChats() {

            tableModel.setRowCount(0);

            Set<String> done = new HashSet<>();

            for (String key : chatDatabase.keySet()) {

                if (done.contains(key)) continue;

                String[] names = key.split(":");

                if (names.length >= 2) {

                    String p1 = names[0];
                    String p2 = names[1];

                    if (!done.contains(p2 + ":" + p1)) {

                        tableModel.addRow(
                                new Object[]{p1, p2});

                        done.add(key);
                    }
                }
            }
        }

        // ================= VIEW BUTTON =================
        private void viewSelectedChat() {

            String p1 = (String) person1Combo.getSelectedItem();
            String p2 = (String) person2Combo.getSelectedItem();

            if (p1 == null || p2 == null ||
                    p1.equals("Select Person") ||
                    p2.equals("Select Person")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select both persons!");

                return;
            }

            if (p1.equals(p2)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select two different persons!");

                return;
            }

            loadChatBetween(p1, p2);
        }

        // ================= LOAD CHAT =================
        private void loadChatBetween(String p1, String p2) {

            List<ChatMessage> list =
                    getChatHistory(p1, p2);

            if (list.isEmpty()) {

                chatArea.setText(
                        "No chat history found.");

                return;
            }

            StringBuilder sb = new StringBuilder();

            sb.append("=========== CHAT HISTORY ===========\n");
            sb.append("Between: ").append(p1)
                    .append(" and ").append(p2).append("\n");

            sb.append("Total Messages: ")
                    .append(list.size()).append("\n");

            sb.append("===================================\n\n");

            for (ChatMessage msg : list) {
                sb.append(msg.getDisplayMessage()).append("\n");
            }

            chatArea.setText(sb.toString());
            chatArea.setCaretPosition(0);
        }
    }
}
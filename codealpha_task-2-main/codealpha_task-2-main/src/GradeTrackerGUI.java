import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GradeTrackerGUI extends JFrame {
    private JTextField nameField, idField, scoreField;
    private JTextArea scoreArea, outputArea;
    private ArrayList<Integer> currentScores;
    private GradeManager manager;
    private ImageIcon logoIcon = new ImageIcon("assets/cute_logo.png");

    public GradeTrackerGUI() {
        setTitle("Student Grade Tracker");
        setSize(900, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        manager = new GradeManager();
        currentScores = new ArrayList<>();

        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 15);
        Font textFont = new Font("Segoe UI", Font.PLAIN, 15);

        JPanel headerPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(153, 204, 255); // Soft Sky
                Color color2 = new Color(255, 204, 229); // Pastel Pink
                GradientPaint gp = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setPreferredSize(new Dimension(900, 90));
        JLabel title = new JLabel(" Student Grade Tracker", JLabel.CENTER);
        title.setFont(new Font("Pacifico", Font.PLAIN, 30));
        title.setForeground(new Color(70, 70, 70));
        JLabel logo = new JLabel(logoIcon);
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        headerPanel.add(logo);
        headerPanel.add(title);
        add(headerPanel, BorderLayout.NORTH);

        nameField = new JTextField();
        idField = new JTextField();
        scoreField = new JTextField();
        scoreArea = new JTextArea(3, 20);
        scoreArea.setEditable(false);
        scoreArea.setLineWrap(true);
        scoreArea.setFont(textFont);
        scoreArea.setBackground(new Color(255, 255, 255, 180));

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("JetBrains Mono", Font.PLAIN, 14));
        outputArea.setBackground(new Color(255, 250, 255));
        outputArea.setForeground(new Color(60, 60, 60));
        outputArea.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 255), 2));

        JButton addScoreBtn = new JButton("Add Score");
        JButton addStudentBtn = new JButton("Add Student");
        JButton showReportBtn = new JButton("Show Report");

        JButton[] buttons = {addScoreBtn, addStudentBtn, showReportBtn};
        for (JButton btn : buttons) {
            btn.setBackground(new Color(255, 182, 193));
            btn.setForeground(Color.WHITE);
            btn.setFont(buttonFont);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createLineBorder(Color.WHITE));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setPreferredSize(new Dimension(160, 40));
            btn.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(new Color(255, 105, 180));
                }
                public void mouseExited(MouseEvent e) {
                    btn.setBackground(new Color(255, 182, 193));
                }
            });
        }

        JTextField[] fields = {nameField, idField, scoreField};
        for (JTextField field : fields) {
            field.setFont(textFont);
            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(173, 216, 230), 2),
                    BorderFactory.createEmptyBorder(6, 10, 6, 10)));
            field.setBackground(new Color(255, 255, 255, 230));
        }

        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 15, 15));
        inputPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(200, 200, 255), 2), "Enter Student Details"));
        inputPanel.setBackground(new Color(245, 245, 255));

        JLabel nameLabel = new JLabel("Name:");
        JLabel idLabel = new JLabel("Student ID:");
        JLabel scoreLabel = new JLabel("Enter Score:");
        JLabel scoresLabel = new JLabel("Scores Added:");

        JLabel[] labels = {nameLabel, idLabel, scoreLabel, scoresLabel};
        for (JLabel lbl : labels) {
            lbl.setFont(labelFont);
            lbl.setForeground(new Color(60, 60, 60));
        }

        inputPanel.add(nameLabel); inputPanel.add(nameField);
        inputPanel.add(idLabel); inputPanel.add(idField);
        inputPanel.add(scoreLabel); inputPanel.add(scoreField);
        inputPanel.add(addScoreBtn); inputPanel.add(scoresLabel);
        inputPanel.add(new JScrollPane(scoreArea));
        inputPanel.add(addStudentBtn);
        inputPanel.add(showReportBtn);

        add(inputPanel, BorderLayout.WEST);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        addScoreBtn.addActionListener(e -> {
            try {
                int score = Integer.parseInt(scoreField.getText());
                currentScores.add(score);
                scoreArea.append(score + " ");
                scoreField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid score.");
            }
        });

        addStudentBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String id = idField.getText().trim();

            if (name.isEmpty() || id.isEmpty() || currentScores.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields and add at least one score.");
                return;
            }

            Student s = new Student(name, id);
            for (int score : currentScores) {
                s.addScore(score);
            }

            manager.addStudent(s);
            nameField.setText("");
            idField.setText("");
            scoreField.setText("");
            scoreArea.setText("");
            currentScores.clear();
            JOptionPane.showMessageDialog(this, "Student added successfully!");
        });

        showReportBtn.addActionListener(e -> {
            outputArea.setText(manager.getReport());
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GradeTrackerGUI().setVisible(true));
    }
}

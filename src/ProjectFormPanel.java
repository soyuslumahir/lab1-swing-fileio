import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProjectFormPanel extends JPanel {

    private JTextField projectNameField;
    private JTextField teamLeaderField;
    private JTextField startDateField;

    private JComboBox<String> teamSizeBox;
    private JComboBox<String> projectTypeBox;

    private JButton saveButton;
    private JButton clearButton;

    public ProjectFormPanel() {

        setLayout(new GridLayout(7, 2, 5, 5));

        add(new JLabel("Project Name:"));
        projectNameField = new JTextField();
        add(projectNameField);

        add(new JLabel("Team Leader:"));
        teamLeaderField = new JTextField();
        add(teamLeaderField);

        add(new JLabel("Team Size:"));
        String[] sizes = {"1–3", "4–6", "7–10", "10+"};
        teamSizeBox = new JComboBox<>(sizes);
        add(teamSizeBox);

        add(new JLabel("Project Type:"));
        String[] types = {"Web", "Mobile", "Desktop", "API"};
        projectTypeBox = new JComboBox<>(types);
        add(projectTypeBox);

        add(new JLabel("Start Date (DD/MM/YYYY):"));
        startDateField = new JTextField();
        add(startDateField);

        saveButton = new JButton("Save");
        clearButton = new JButton("Clear");

        add(saveButton);
        add(clearButton);

        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String projectName = projectNameField.getText().trim();
                String teamLeader = teamLeaderField.getText().trim();
                String startDate = startDateField.getText().trim();
                String teamSize = (String) teamSizeBox.getSelectedItem();
                String projectType = (String) projectTypeBox.getSelectedItem();

                if (projectName.isEmpty() || teamLeader.isEmpty() || startDate.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Please fill in all fields!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try (FileWriter fw = new FileWriter("projects.txt", true);
                     BufferedWriter bw = new BufferedWriter(fw)) {

                    DateTimeFormatter formatter =
                            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

                    String recordTime =
                            LocalDateTime.now().format(formatter);

                    bw.write("=== Project Entry ===\n");
                    bw.write("Project Name  : " + projectName + "\n");
                    bw.write("Team Leader   : " + teamLeader + "\n");
                    bw.write("Team Size     : " + teamSize + "\n");
                    bw.write("Project Type  : " + projectType + "\n");
                    bw.write("Start Date    : " + startDate + "\n");
                    bw.write("Record Time   : " + recordTime + "\n");
                    bw.write("====================\n\n");

                    JOptionPane.showMessageDialog(null,
                            "Project saved successfully!");

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null,
                            "Error writing to file!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                projectNameField.setText("");
                teamLeaderField.setText("");
                startDateField.setText("");

                teamSizeBox.setSelectedIndex(0);
                projectTypeBox.setSelectedIndex(0);
            }
        });
    }
}
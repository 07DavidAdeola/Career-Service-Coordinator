
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;

public class AddOpportunity extends JFrame implements ActionListener {

    JTextField companyField;
    JTextField jobTitleField;
    JTextField deadlineField;
    JTextField skillsField;

    JButton saveButton;
    JButton clearButton;

    public AddOpportunity() {

        setTitle("Add Internship Opportunity");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Company Name:"));
        companyField = new JTextField();
        add(companyField);

        add(new JLabel("Job Title:"));
        jobTitleField = new JTextField();
        add(jobTitleField);

        add(new JLabel("Submission Deadline:"));
        deadlineField = new JTextField();
        add(deadlineField);

        add(new JLabel("Required Skills:"));
        skillsField = new JTextField();
        add(skillsField);

        saveButton = new JButton("Save Opportunity");
        clearButton = new JButton("Clear");

        saveButton.addActionListener(this);
        clearButton.addActionListener(this);

        add(saveButton);
        add(clearButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == saveButton) {

            String company = companyField.getText().trim();
            String jobTitle = jobTitleField.getText().trim();
            String deadline = deadlineField.getText().trim();
            String skills = skillsField.getText().trim();

            if (company.isEmpty() || jobTitle.isEmpty()
                    || deadline.isEmpty() || skills.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill in all fields.");

                return;
            }

            if ((company + jobTitle + deadline + skills).contains(";")) {
                JOptionPane.showMessageDialog(this, "Please do not use the ; character.");
                return;
            }

            try {

                FileWriter writer =
                        new FileWriter("src/opportunities.txt", true);

                writer.write(company + ";" + jobTitle + ";"
                        + deadline + ";" + skills);

                writer.write(System.lineSeparator());

                writer.close();

                JOptionPane.showMessageDialog(this,
                        "Opportunity saved successfully!");

                companyField.setText("");
                jobTitleField.setText("");
                deadlineField.setText("");
                skillsField.setText("");

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(this,
                        "Error saving opportunity: " + ex.getMessage());
            }
        }

        if (e.getSource() == clearButton) {

            companyField.setText("");
            jobTitleField.setText("");
            deadlineField.setText("");
            skillsField.setText("");
        }
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class SearchOpportunity extends JFrame implements ActionListener {

    JTextField searchField;
    JTextField companyField;
    JTextField jobTitleField;
    JTextField deadlineField;
    JTextField skillsField;



    JButton searchButton;
    JButton updateButton;

    String selectedRecord = "";

    public SearchOpportunity() {

        setTitle("Search Internship Opportunity");
        setSize(550, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(8, 2, 10, 10));

        add(new JLabel("Search Company Name:"));

        searchField = new JTextField();
        add(searchField);

        searchButton = new JButton("Search");
        searchButton.addActionListener(this);
        add(searchButton);

        add(new JLabel("Search Results:"));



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

        updateButton = new JButton("Update Opportunity");
        updateButton.addActionListener(this);
        add(updateButton);

        add(new JLabel(""));

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == searchButton) {

            searchOpportunity();

        } else if (e.getSource() == updateButton) {

            updateOpportunity();

        }
    }

    private void searchOpportunity() {

        String company = searchField.getText().trim();

        if (company.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a company name.");

            return;
        }

        try {

            BufferedReader reader = new BufferedReader(
                    new FileReader("src/opportunities.txt"));

            String line;
            boolean found = false;


            selectedRecord = "";

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(";", -1);

                if (data.length == 4 &&
                        data[0].equalsIgnoreCase(company)) {



                    if (!found) {

                        selectedRecord = line;

                        companyField.setText(data[0]);
                        jobTitleField.setText(data[1]);
                        deadlineField.setText(data[2]);
                        skillsField.setText(data[3]);

                        found = true;
                    }
                }
            }

            reader.close();

            if (found) {

                JOptionPane.showMessageDialog(this,
                        "Opportunity found!");

            } else {

                JOptionPane.showMessageDialog(this,
                        "No opportunities found.");

            }

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(this,
                    "Could not read opportunities.txt.");
        }
    }

    private void updateOpportunity() {

        if (selectedRecord.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please search for an opportunity first.");

            return;
        }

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

            JOptionPane.showMessageDialog(this,
                    "Please do not enter a semicolon (;).");

            return;
        }

        try {

            File inputFile = new File("src/opportunities.txt");
            File tempFile = new File("src/temp.txt");

            BufferedReader reader = new BufferedReader(
                    new FileReader(inputFile));

            BufferedWriter writer = new BufferedWriter(
                    new FileWriter(tempFile));

            String line;
            boolean updated = false;

            while ((line = reader.readLine()) != null) {

                if (!updated && line.equals(selectedRecord)) {

                    writer.write(company + ";" + jobTitle + ";"
                            + deadline + ";" + skills);

                    updated = true;

                } else {

                    writer.write(line);
                }

                writer.newLine();
            }

            reader.close();
            writer.close();

            if (updated) {

                if (inputFile.delete()) {

                    if (!tempFile.renameTo(inputFile)) {

                        JOptionPane.showMessageDialog(this,
                                "Could not replace the original file.");

                        return;
                    }

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Could not update the original file.");

                    return;
                }

                JOptionPane.showMessageDialog(this,
                        "Opportunity updated successfully!");

                searchField.setText(company);
                searchOpportunity();

            } else {

                tempFile.delete();

                JOptionPane.showMessageDialog(this,
                        "Opportunity could not be found.");
            }

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(this,
                    "Error updating opportunity: " + ex.getMessage());
        }
    }
}

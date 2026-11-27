import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CoordinatorMenu extends JFrame implements ActionListener {

    JButton addButton;
    JButton searchButton;

    public CoordinatorMenu() {

        setTitle("Career Services Coordinator");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(3, 1, 10, 10));

        JLabel title = new JLabel(
                "Career Services Coordinator",
                JLabel.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 20));

        addButton = new JButton("Add Internship Opportunity");
        searchButton = new JButton("Search Opportunity");

        addButton.addActionListener(this);
        searchButton.addActionListener(this);

        add(title);
        add(addButton);
        add(searchButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {

            new AddOpportunity();

        } else if (e.getSource() == searchButton) {

            new SearchOpportunity();

        }
    }
}

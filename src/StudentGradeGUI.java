import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class StudentGradeGUI {

    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<Double> grades = new ArrayList<>();
  
    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Grade Manager");
        frame.setSize(450, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JLabel nameLabel = new JLabel("Student Name:");
        JTextField nameField = new JTextField(20);

        JLabel gradeLabel = new JLabel("Grade:");
        JTextField gradeField = new JTextField(20);

        JButton addButton = new JButton("Add Student");
        JButton reportButton = new JButton("Show Report");

        JTextArea output = new JTextArea(15, 35);
        output.setEditable(false);

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(gradeLabel);
        frame.add(gradeField);
        frame.add(addButton);
        frame.add(reportButton);
        frame.add(new JScrollPane(output));

        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                double grade = Double.parseDouble(gradeField.getText());

                names.add(name);
                grades.add(grade);

                output.append(name + " added successfully.\n");

                nameField.setText("");
                gradeField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Enter a valid grade.");
            }
        });

        reportButton.addActionListener(e -> {
            if (grades.isEmpty()) {
                output.setText("No student data available.");
                return;
            }

            double total = 0;
            double highest = grades.get(0);
            double lowest = grades.get(0);

            output.setText("===== Student Report =====\n\n");

            for (int i = 0; i < names.size(); i++) {
                output.append(names.get(i) + " : " + grades.get(i) + "\n");

                total += grades.get(i);

                if (grades.get(i) > highest)
                    highest = grades.get(i);

                if (grades.get(i) < lowest)
                    lowest = grades.get(i);
            }

            double average = total / grades.size();

            output.append("\nAverage : " + average);
            output.append("\nHighest : " + highest);
            output.append("\nLowest  : " + lowest);
        });

        frame.setVisible(true);
    }
}
package src;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class AddStudent extends JFrame  {
    private JPanel mainPanel;
    private JPanel headerPanel;
    private JPanel formPanel;
    private JPanel buttomsPanel;
    private JButton saveStudentButton;
    private JButton cancelButton;
    private JTextField idField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField emailField;
    private JTextField phoneField;



    public AddStudent(DefaultTableModel model) {

        setTitle("Add New Student");
        setContentPane(mainPanel);

        setSize(600, 600);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        saveStudentButton.addActionListener(e -> {

            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String age = ageField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();


            if (id.isEmpty() || name.isEmpty() || age.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields");
                return;
            }

            try {
                int studentAge = Integer.parseInt(age);
                if (studentAge < 18) {
                    JOptionPane.showMessageDialog(this, "Age must be greater than 18");
                    return;
                }

            }
            catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid age!");
                return;
            }

            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 0).toString().equals(id)) {
                    JOptionPane.showMessageDialog(this, "Student ID already exists!");
                    return;
                }
            }


            model.addRow(new Object[]{id, name, age, email, phone});

            JOptionPane.showMessageDialog(this, "Student added successfully!");
            dispose();
        });


        cancelButton.addActionListener(e -> dispose());
        setVisible(true);
    }
}

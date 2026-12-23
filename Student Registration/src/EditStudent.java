package src;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EditStudent extends JFrame {

        private JPanel mainPanel;
        private JPanel headerPanel;
        private JPanel bodyPanel;
        private JPanel IdPanel;
        private JPanel NamePanel;
        private JPanel AgePanel;
        private JPanel EmailPanel;
        private JPanel PhonePanel;
        private JPanel ButtomsPanel;

        private JTextField idField;
        private JTextField nameField;
        private JTextField ageField;
        private JTextField emailField;
        private JTextField phoneField;

        private JButton saveChangesButton;
        private JButton cancelButton;

        public EditStudent(DefaultTableModel model, int selectedRow) {

            setTitle("Edit Student");
            setContentPane(mainPanel);
            setSize(500, 400);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            idField.setText(model.getValueAt(selectedRow, 0).toString());
            nameField.setText(model.getValueAt(selectedRow, 1).toString());
            ageField.setText(model.getValueAt(selectedRow, 2).toString());
            emailField.setText(model.getValueAt(selectedRow, 3).toString());
            phoneField.setText(model.getValueAt(selectedRow, 4).toString());


            saveChangesButton.addActionListener(e -> {

                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                String age = ageField.getText().trim();
                String email = emailField.getText().trim();
                String phone = phoneField.getText().trim();


                if (id.isEmpty() || name.isEmpty() || age.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill in all fields!");
                    return;
                }

                try {
                    int studentAge = Integer.parseInt(age);
                    if (studentAge <18) {
                        JOptionPane.showMessageDialog(this, "Age must be greater than 18!");
                        return;
                    }
                }
                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid age!");
                    return;
                }

                String oldID = model.getValueAt(selectedRow, 0).toString();

                if (!id.equals(oldID)) {
                    for (int i = 0; i < model.getRowCount(); i++) {
                        if (model.getValueAt(i, 0).toString().equals(id)) {
                            JOptionPane.showMessageDialog(this, "Student ID already exists!");
                            return;
                        }
                    }
                }

                model.setValueAt(id, selectedRow, 0);
                model.setValueAt(name, selectedRow, 1);
                model.setValueAt(age, selectedRow, 2);
                model.setValueAt(email, selectedRow, 3);
                model.setValueAt(phone, selectedRow, 4);

                JOptionPane.showMessageDialog(this, "Student updated successfully!");
                dispose();
            });


            cancelButton.addActionListener(e -> {
                dispose();
            });

            setVisible(true);
        }
}

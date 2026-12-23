package src;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentsPanel extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;
    private JPanel headerpanel;
    private JPanel buttomspanel;

    public StudentsPanel() {
        setTitle("Student Management System" );
        setSize(800, 600);
        setContentPane(mainPanel);

        String[] columnsNames = {"ID", "Name", "Age", "Email", "Phone"};

        DefaultTableModel model = new DefaultTableModel(columnsNames, 0);
        studentTable.setModel(model);

        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Rawan", "21", "rawan@gmail.com", "12456789"});



        addNewButton.addActionListener(e -> {
            new AddStudent(model);
        });


        editButton.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a student first!");
                return;
            }
            new EditStudent(model, selectedRow);
        });



        deleteButton.addActionListener(e -> {

            int selectedRow = studentTable.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a student first!");
                return;
            }

            String id = studentTable.getValueAt(selectedRow, 0).toString();
            String name = studentTable.getValueAt(selectedRow, 1).toString();
            String age = studentTable.getValueAt(selectedRow, 2).toString();
            String email = studentTable.getValueAt(selectedRow, 3).toString();
            String phone = studentTable.getValueAt(selectedRow, 4).toString();


            String message = "Are you sure you want to delete this student?\n\n"
                    + "Student ID: " + id + "\n"
                    + "Name: " + name + "\n"
                    + "Age: " + age + "\n"
                    + "Email: " + email + "\n"
                    + "Phone: " + phone;

            int choice = JOptionPane.showConfirmDialog(this, message, "Delete Student", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (choice == JOptionPane.YES_OPTION) {
                ((DefaultTableModel) studentTable.getModel()).removeRow(selectedRow);
                JOptionPane.showMessageDialog(this, "Student deleted successfully!");
            }

        });





        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}

package ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.Booking;
import model.Route;
import service.BookingService;

/**
 - The app window is a form, Add/Update/Delete/Clear buttons and a table of bookings.
 - It only handles the screen. All the rules are in BookingService.
 */
public class BookingForm {

    private BookingService service;

    private JFrame frame = new JFrame("Campus Transport - Seat Booking");
    private JTextField studentIdField = new JTextField();
    private JTextField nameField = new JTextField();
    private JComboBox<Route> routeBox;
    private JComboBox<String> stopBox = new JComboBox<>();
    private JTextField dateField = new JTextField();
    private DefaultTableModel tableModel =
            new DefaultTableModel(new String[] {"ID", "Student ID", "Name", "Route", "Stop", "Date"}, 0);
    private JTable table = new JTable(tableModel);

    public BookingForm(BookingService service, Route[] routes) {
        this.service = service;
        routeBox = new JComboBox<>(routes);

        // Form fields with labels
        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        form.add(new JLabel("Student ID (e.g. 25P-1234):"));
        form.add(studentIdField);
        form.add(new JLabel("Student Name:"));
        form.add(nameField);
        form.add(new JLabel("Route:"));
        form.add(routeBox);
        form.add(new JLabel("Stop:"));
        form.add(stopBox);
        form.add(new JLabel("Travel Date (YYYY-MM-DD):"));
        form.add(dateField);

        // Buttons
        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");
        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        JPanel top = new JPanel(new BorderLayout());
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);
        frame.add(top, BorderLayout.NORTH);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);

        // What happens on each click
        addButton.addActionListener(e -> addBooking());
        updateButton.addActionListener(e -> updateBooking());
        deleteButton.addActionListener(e -> deleteBooking());
        clearButton.addActionListener(e -> clearForm());
        routeBox.addActionListener(e -> loadStops());
        table.getSelectionModel().addListSelectionListener(e -> fillForm());

        table.setDefaultEditor(Object.class, null); // the table can't be typed in
        loadStops();
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null); // open in the middle of the screen
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void show() {
        frame.setVisible(true);
    }

    // CREATE
    private void addBooking() {
        try {
            service.addBooking(studentIdField.getText(), nameField.getText(),
                    (Route) routeBox.getSelectedItem(), (String) stopBox.getSelectedItem(), dateField.getText());
            refreshTable();
            clearForm();
            showMessage("Booking added.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    // READ: shows all bookings in the table
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Booking b : service.getAllBookings()) {
            tableModel.addRow(new Object[] {
                b.getId(), b.getStudentId(), b.getStudentName(), b.getRoute(), b.getStop(), b.getTravelDate()
            });
        }
    }

    // UPDATE
    private void updateBooking() {
        int id = selectedId();
        if (id == -1) {
            return;
        }
        try {
            service.updateBooking(id, (Route) routeBox.getSelectedItem(),
                    (String) stopBox.getSelectedItem(), dateField.getText());
            refreshTable();
            clearForm();
            showMessage("Booking updated.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    // DELETE
    private void deleteBooking() {
        int id = selectedId();
        if (id == -1) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(frame, "Delete this booking?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            service.deleteBooking(id);
            refreshTable();
            clearForm();
            showMessage("Booking deleted.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    // When a row is clicked, show that booking in the form so it can be changed.
    private void fillForm() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return;
        }
        Booking b = service.getBooking((int) tableModel.getValueAt(row, 0));
        studentIdField.setText(b.getStudentId());
        nameField.setText(b.getStudentName());
        routeBox.setSelectedItem(b.getRoute());
        stopBox.setSelectedItem(b.getStop());
        dateField.setText(b.getTravelDate().toString());
        // The student of a booking can't be changed.
        studentIdField.setEnabled(false);
        nameField.setEnabled(false);
    }

    private void clearForm() {
        table.clearSelection();
        studentIdField.setText("");
        nameField.setText("");
        dateField.setText("");
        studentIdField.setEnabled(true);
        nameField.setEnabled(true);
    }

    // Shows only the stops of the chosen route.
    private void loadStops() {
        stopBox.removeAllItems();
        Route route = (Route) routeBox.getSelectedItem();
        for (String stop : route.getStops()) {
            stopBox.addItem(stop);
        }
    }

    // The ID of the selected row, or -1 if nothing is selected.
    private int selectedId() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Select a booking in the table first.");
            return -1;
        }
        return (int) tableModel.getValueAt(row, 0);
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(frame, message, "Done", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(frame, message, "Invalid input", JOptionPane.ERROR_MESSAGE);
    }
}

package librarymanagement.gui;

import javax.swing.JTextField;
import librarymanagement.data.DataStore;
import librarymanagement.model.Customer;
import librarymanagement.model.Date;

public class CustomerPanel extends RecordPanel {

    private static final String[] COLUMNS = {"ID", "Name", "Phone", "Email", "Join Date",
        "Books in Hand"};

    private JTextField nameField = new JTextField();
    private JTextField phoneField = new JTextField();
    private JTextField emailField = new JTextField();
    private DatePicker joinPicker = new DatePicker(false);

    public CustomerPanel(DataStore store) {
        super(store, "Customers", COLUMNS);
        addField("Full name", nameField);
        addField("Phone", phoneField);
        addField("Email", emailField);
        addField("Join date", joinPicker);
        refresh();
    }

    @Override
    protected void fillTable() {
        for (Customer customer : store.getCustomers()) {
            int booksInHand = store.getBooksInHand(customer.getCustomerId());
            Object[] row = {customer.getCustomerId(), customer.getFullName(), customer.getPhone(),
                customer.getEmail(), customer.getJoinDate(), booksInHand};
            tableModel.addRow(row);
        }
    }

    @Override
    protected void showRecord(int id) {
        Customer customer = store.findCustomer(id);
        nameField.setText(customer.getFullName());
        phoneField.setText(customer.getPhone());
        emailField.setText(customer.getEmail());
        joinPicker.setDate(customer.getJoinDate());
    }

    @Override
    protected void clearForm() {
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        joinPicker.setDate(Date.today());
    }

    @Override
    protected void addRecord() throws Exception {
        String name = getText(nameField.getText(), "Full name");
        String phone = getText(phoneField.getText(), "Phone");
        String email = getText(emailField.getText(), "Email");
        store.addCustomer(name, phone, email, joinPicker.getDate());
    }

    @Override
    protected void updateRecord(int id) throws Exception {
        String name = getText(nameField.getText(), "Full name");
        String phone = getText(phoneField.getText(), "Phone");
        String email = getText(emailField.getText(), "Email");
        store.updateCustomer(id, name, phone, email, joinPicker.getDate());
    }

    @Override
    protected void deleteRecord(int id) throws Exception {
        store.deleteCustomer(id);
    }
}

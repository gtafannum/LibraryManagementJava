package librarymanagement.gui;

import javax.swing.JComboBox;
import librarymanagement.data.DataStore;
import librarymanagement.model.Book;
import librarymanagement.model.Customer;
import librarymanagement.model.Date;
import librarymanagement.model.Loan;

public class LoanPanel extends RecordPanel {

    private static final String[] COLUMNS = {"ID", "Customer", "Book", "Borrowed", "Due",
        "Returned", "Status"};

    private JComboBox<Customer> customerBox = new JComboBox<>();
    private JComboBox<Book> bookBox = new JComboBox<>();
    private DatePicker borrowPicker = new DatePicker(false);
    private DatePicker duePicker = new DatePicker(false);
    private DatePicker returnPicker = new DatePicker(true);

    public LoanPanel(DataStore store) {
        super(store, "Loans", COLUMNS);
        addField("Customer", customerBox);
        addField("Book", bookBox);
        addField("Borrow date", borrowPicker);
        addField("Due date", duePicker);
        addField("Return date (empty until returned)", returnPicker);
        refresh();
    }

    @Override
    protected void fillTable() {
        for (Loan loan : store.getLoans()) {
            Customer customer = store.findCustomer(loan.getCustomerId());
            Book book = store.findBook(loan.getBookId());
            Object[] row = {loan.getLoanId(), customer.getFullName(), book.getTitle(),
                loan.getBorrowDate(), loan.getDueDate(), loan.getReturnDate(), loan.getStatus()};
            tableModel.addRow(row);
        }
    }

    @Override
    protected void showRecord(int id) {
        Loan loan = store.findLoan(id);
        customerBox.setSelectedItem(store.findCustomer(loan.getCustomerId()));
        bookBox.setSelectedItem(store.findBook(loan.getBookId()));
        borrowPicker.setDate(loan.getBorrowDate());
        duePicker.setDate(loan.getDueDate());
        returnPicker.setDate(loan.getReturnDate());
    }

    @Override
    protected void clearForm() {
        customerBox.removeAllItems();
        for (Customer customer : store.getCustomers()) {
            customerBox.addItem(customer);
        }
        bookBox.removeAllItems();
        for (Book book : store.getBooks()) {
            bookBox.addItem(book);
        }
        customerBox.setSelectedItem(null);
        bookBox.setSelectedItem(null);
        borrowPicker.setDate(Date.today());
        duePicker.setDate(Date.today().plusDays(14));
        returnPicker.setDate(null);
    }

    private void checkChoices() throws Exception {
        if (customerBox.getSelectedItem() == null) {
            throw new Exception("Please choose a customer.");
        }
        if (bookBox.getSelectedItem() == null) {
            throw new Exception("Please choose a book.");
        }
    }

    @Override
    protected void addRecord() throws Exception {
        checkChoices();
        Customer customer = (Customer) customerBox.getSelectedItem();
        Book book = (Book) bookBox.getSelectedItem();
        store.addLoan(customer, book, borrowPicker.getDate(), duePicker.getDate(),
            returnPicker.getDate());
    }

    @Override
    protected void updateRecord(int id) throws Exception {
        checkChoices();
        Customer customer = (Customer) customerBox.getSelectedItem();
        Book book = (Book) bookBox.getSelectedItem();
        store.updateLoan(id, customer, book, borrowPicker.getDate(), duePicker.getDate(),
            returnPicker.getDate());
    }

    @Override
    protected void deleteRecord(int id) throws Exception {
        store.deleteLoan(id);
    }
}

package librarymanagement.gui;

import librarymanagement.data.DataStore;
import librarymanagement.model.Book;
import librarymanagement.model.Customer;
import librarymanagement.model.Loan;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class DashboardPanel extends JPanel implements Page {

    private DataStore store;
    private JLabel bookLabel = new JLabel();
    private JLabel customerLabel = new JLabel();
    private JLabel borrowedLabel = new JLabel();
    private JLabel overdueLabel = new JLabel();
    private DefaultTableModel tableModel;

    public DashboardPanel(DataStore store) {
        this.store = store;

        JPanel topPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        topPanel.add(createBox("Book Titles", bookLabel));
        topPanel.add(createBox("Customers", customerLabel));
        topPanel.add(createBox("Books Borrowed", borrowedLabel));
        topPanel.add(createBox("Overdue", overdueLabel));

        String[] columns = {"Loan ID", "Customer", "Book", "Due Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        Theme.styleTable(table);

        JLabel titleLabel = new JLabel("Dashboard");
        titleLabel.setFont(Theme.TITLE_FONT);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 15));
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 20, 20, 20));
        add(titleLabel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        refresh();
    }

    private JPanel createBox(String name, JLabel valueLabel) {
        valueLabel.setFont(Theme.TITLE_FONT);
        valueLabel.setForeground(Theme.MAIN_COLOR);
        JPanel box = new JPanel(new GridLayout(2, 1));
        box.setBackground(Color.WHITE);
        box.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        box.add(new JLabel(name));
        box.add(valueLabel);
        return box;
    }

    @Override
    public void refresh() {
        bookLabel.setText("" + store.getBooks().size());
        customerLabel.setText("" + store.getCustomers().size());
        borrowedLabel.setText("" + store.countBorrowed());
        overdueLabel.setText("" + store.countOverdue());

        tableModel.setRowCount(0);
        ArrayList<Loan> loans = store.getLoans();
        for (int i = loans.size() - 1; i >= 0; i--) {
            Loan loan = loans.get(i);
            Customer customer = store.findCustomer(loan.getCustomerId());
            Book book = store.findBook(loan.getBookId());
            Object[] row = {loan.getLoanId(), customer.getFullName(), book.getTitle(),
                loan.getDueDate(), loan.getStatus()};
            tableModel.addRow(row);
        }
    }
}

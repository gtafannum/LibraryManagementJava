package librarymanagement.gui;

import librarymanagement.data.DataStore;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public abstract class RecordPanel extends JPanel implements Page {

    protected DataStore store;
    protected DefaultTableModel tableModel;

    private JTable table;
    private JPanel formPanel = new JPanel(new GridLayout(0, 1));
    private JButton addButton = new JButton("Add");
    private JButton updateButton = new JButton("Update");
    private JButton deleteButton = new JButton("Delete");
    private JButton clearButton = new JButton("Clear");

    public RecordPanel(DataStore store, String title, String[] columns) {
        this.store = store;
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        Theme.styleTable(table);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(Theme.TITLE_FONT);

        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 20, 20, 20));
        add(titleLabel, BorderLayout.NORTH);
        add(createLeftPanel(), BorderLayout.WEST);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> rowSelected());
        addButton.addActionListener(e -> addClicked());
        updateButton.addActionListener(e -> updateClicked());
        deleteButton.addActionListener(e -> deleteClicked());
        clearButton.addActionListener(e -> refresh());
    }

    protected abstract void fillTable();

    protected abstract void showRecord(int id);

    protected abstract void clearForm();

    protected abstract void addRecord() throws Exception;

    protected abstract void updateRecord(int id) throws Exception;

    protected abstract void deleteRecord(int id) throws Exception;

    @Override
    public void refresh() {
        table.clearSelection();
        tableModel.setRowCount(0);
        fillTable();
        clearForm();
        updateButtons();
    }

    protected void addField(String labelText, JComponent field) {
        JLabel label = new JLabel(labelText);
        label.setFont(Theme.LABEL_FONT);
        formPanel.add(label);
        formPanel.add(field);
    }

    protected String getText(String text, String fieldName) throws Exception {
        text = text.trim();
        if (text.isEmpty()) {
            throw new Exception(fieldName + " is required.");
        }
        return text;
    }

    private JPanel createLeftPanel() {
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        buttonPanel.setOpaque(false);
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        formPanel.setOpaque(false);
        JPanel topPanel = new JPanel(new BorderLayout(0, 15));
        topPanel.setOpaque(false);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));
        leftPanel.setPreferredSize(new Dimension(320, 0));
        leftPanel.add(topPanel, BorderLayout.NORTH);
        return leftPanel;
    }

    private int getSelectedId() {
        int row = table.getSelectedRow();
        return (int) tableModel.getValueAt(row, 0);
    }

    private void rowSelected() {
        if (table.getSelectedRow() >= 0) {
            showRecord(getSelectedId());
        }
        updateButtons();
    }

    private void updateButtons() {
        boolean selected = table.getSelectedRow() >= 0;
        addButton.setEnabled(!selected);
        updateButton.setEnabled(selected);
        deleteButton.setEnabled(selected);
    }

    private void addClicked() {
        try {
            addRecord();
            refresh();
            showMessage("Record added.");
        } catch (NumberFormatException e) {
            showMessage("Please type a valid number.");
        } catch (Exception e) {
            showMessage(e.getMessage());
        }
    }

    private void updateClicked() {
        try {
            updateRecord(getSelectedId());
            refresh();
            showMessage("Record updated.");
        } catch (NumberFormatException e) {
            showMessage("Please type a valid number.");
        } catch (Exception e) {
            showMessage(e.getMessage());
        }
    }

    private void deleteClicked() {
        int answer = JOptionPane.showConfirmDialog(this, "Delete this record?",
            "Delete", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            deleteRecord(getSelectedId());
            refresh();
            showMessage("Record deleted.");
        } catch (Exception e) {
            showMessage(e.getMessage());
        }
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}

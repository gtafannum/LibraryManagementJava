package librarymanagement.gui;

import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import librarymanagement.data.DataStore;
import librarymanagement.model.Book;
import librarymanagement.model.BookCategory;

public class BookPanel extends RecordPanel {

    private static final String[] COLUMNS = {"ID", "Code", "Title", "Writer", "Category",
        "Copies", "Available"};

    private JTextField codeField = new JTextField();
    private JTextField titleField = new JTextField();
    private JTextField writerField = new JTextField();
    private JTextField copiesField = new JTextField();
    private JRadioButton fictionButton = new JRadioButton("Fiction");
    private JRadioButton nonFictionButton = new JRadioButton("Non-fiction");
    private JRadioButton textbookButton = new JRadioButton("Textbook");

    public BookPanel(DataStore store) {
        super(store, "Books", COLUMNS);

        ButtonGroup categoryGroup = new ButtonGroup();
        categoryGroup.add(fictionButton);
        categoryGroup.add(nonFictionButton);
        categoryGroup.add(textbookButton);

        JPanel categoryPanel = new JPanel();
        categoryPanel.setOpaque(false);
        categoryPanel.add(fictionButton);
        categoryPanel.add(nonFictionButton);
        categoryPanel.add(textbookButton);

        addField("Book code", codeField);
        addField("Title", titleField);
        addField("Writer", writerField);
        addField("Category", categoryPanel);
        addField("Total copies", copiesField);
        refresh();
    }

    private BookCategory getCategory() {
        if (nonFictionButton.isSelected()) {
            return BookCategory.NON_FICTION;
        }
        if (textbookButton.isSelected()) {
            return BookCategory.TEXTBOOK;
        }
        return BookCategory.FICTION;
    }

    @Override
    protected void fillTable() {
        for (Book book : store.getBooks()) {
            Object[] row = {book.getBookId(), book.getBookCode(), book.getTitle(),
                book.getWriterName(), book.getCategory(), book.getTotalCopies(),
                store.getAvailableCopies(book)};
            tableModel.addRow(row);
        }
    }

    @Override
    protected void showRecord(int id) {
        Book book = store.findBook(id);
        codeField.setText(book.getBookCode());
        titleField.setText(book.getTitle());
        writerField.setText(book.getWriterName());
        copiesField.setText("" + book.getTotalCopies());
        fictionButton.setSelected(book.getCategory() == BookCategory.FICTION);
        nonFictionButton.setSelected(book.getCategory() == BookCategory.NON_FICTION);
        textbookButton.setSelected(book.getCategory() == BookCategory.TEXTBOOK);
    }

    @Override
    protected void clearForm() {
        codeField.setText("");
        titleField.setText("");
        writerField.setText("");
        copiesField.setText("1");
        fictionButton.setSelected(true);
    }

    @Override
    protected void addRecord() throws Exception {
        String code = getText(codeField.getText(), "Book code");
        String title = getText(titleField.getText(), "Title");
        String writer = getText(writerField.getText(), "Writer");
        int copies = Integer.parseInt(copiesField.getText().trim());
        store.addBook(code, title, writer, getCategory(), copies);
    }

    @Override
    protected void updateRecord(int id) throws Exception {
        String code = getText(codeField.getText(), "Book code");
        String title = getText(titleField.getText(), "Title");
        String writer = getText(writerField.getText(), "Writer");
        int copies = Integer.parseInt(copiesField.getText().trim());
        store.updateBook(id, code, title, writer, getCategory(), copies);
    }

    @Override
    protected void deleteRecord(int id) throws Exception {
        store.deleteBook(id);
    }
}

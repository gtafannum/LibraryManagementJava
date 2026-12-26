package librarymanagement.model;

import java.io.Serializable;

public class Book implements Serializable {

    private static final long serialVersionUID = 1L;

    private int bookId;
    private String bookCode;
    private String title;
    private String writerName;
    private BookCategory category;
    private int totalCopies;

    public Book(int bookId, String bookCode, String title, String writerName,
                BookCategory category, int totalCopies) {
        this.bookId = bookId;
        this.bookCode = bookCode;
        this.title = title;
        this.writerName = writerName;
        this.category = category;
        this.totalCopies = totalCopies;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookCode() {
        return bookCode;
    }

    public void setBookCode(String bookCode) {
        this.bookCode = bookCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getWriterName() {
        return writerName;
    }

    public void setWriterName(String writerName) {
        this.writerName = writerName;
    }

    public BookCategory getCategory() {
        return category;
    }

    public void setCategory(BookCategory category) {
        this.category = category;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    @Override
    public String toString() {
        return title;
    }
}

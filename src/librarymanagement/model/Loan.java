package librarymanagement.model;

import java.io.Serializable;

public class Loan implements Serializable {

    private static final long serialVersionUID = 1L;

    private int loanId;
    private int customerId;
    private int bookId;
    private Date borrowDate;
    private Date dueDate;
    private Date returnDate;

    public Loan(int loanId, int customerId, int bookId, Date borrowDate, Date dueDate,
                Date returnDate) {
        this.loanId = loanId;
        this.customerId = customerId;
        this.bookId = bookId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
    }

    public int getLoanId() {
        return loanId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public Date getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(Date borrowDate) {
        this.borrowDate = borrowDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public String getStatus() {
        if (isReturned()) {
            return "Returned";
        }
        if (dueDate.isBefore(Date.today())) {
            return "Overdue";
        }
        return "Borrowed";
    }
}

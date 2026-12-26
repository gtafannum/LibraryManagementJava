package librarymanagement.data;

import java.io.File;
import java.util.ArrayList;
import librarymanagement.model.Book;
import librarymanagement.model.BookCategory;
import librarymanagement.model.Customer;
import librarymanagement.model.Date;
import librarymanagement.model.Loan;

public class DataStore {

    private String bookFile;
    private String customerFile;
    private String loanFile;

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Customer> customers = new ArrayList<>();
    private ArrayList<Loan> loans = new ArrayList<>();

    public DataStore(String folderName) throws Exception {
        bookFile = folderName + "/books.dat";
        customerFile = folderName + "/customers.dat";
        loanFile = folderName + "/loans.dat";

        File folder = new File(folderName);
        if (folder.exists()) {
            loadAll();
        } else {
            folder.mkdirs();
            addSampleRecords();
        }
    }

    @SuppressWarnings("unchecked")
    private void loadAll() throws Exception {
        books = (ArrayList<Book>) FileStorage.load(bookFile);
        customers = (ArrayList<Customer>) FileStorage.load(customerFile);
        loans = (ArrayList<Loan>) FileStorage.load(loanFile);
    }

    private void saveBooks() throws Exception {
        FileStorage.save(bookFile, books);
    }

    private void saveCustomers() throws Exception {
        FileStorage.save(customerFile, customers);
    }

    private void saveLoans() throws Exception {
        FileStorage.save(loanFile, loans);
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public ArrayList<Loan> getLoans() {
        return loans;
    }

    public Book findBook(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }

    public Customer findCustomer(int customerId) {
        for (Customer customer : customers) {
            if (customer.getCustomerId() == customerId) {
                return customer;
            }
        }
        return null;
    }

    public Loan findLoan(int loanId) {
        for (Loan loan : loans) {
            if (loan.getLoanId() == loanId) {
                return loan;
            }
        }
        return null;
    }

    public int getBorrowedCopies(int bookId) {
        int count = 0;
        for (Loan loan : loans) {
            if (loan.getBookId() == bookId && !loan.isReturned()) {
                count++;
            }
        }
        return count;
    }

    public int getAvailableCopies(Book book) {
        return book.getTotalCopies() - getBorrowedCopies(book.getBookId());
    }

    public int getBooksInHand(int customerId) {
        int count = 0;
        for (Loan loan : loans) {
            if (loan.getCustomerId() == customerId && !loan.isReturned()) {
                count++;
            }
        }
        return count;
    }

    public void addBook(String code, String title, String writer, BookCategory category,
                        int copies) throws Exception {
        checkBook(0, code, copies);
        int newId = 1;
        for (Book book : books) {
            if (book.getBookId() >= newId) {
                newId = book.getBookId() + 1;
            }
        }
        books.add(new Book(newId, code, title, writer, category, copies));
        saveBooks();
    }

    public void updateBook(int bookId, String code, String title, String writer,
                           BookCategory category, int copies) throws Exception {
        checkBook(bookId, code, copies);
        Book book = findBook(bookId);
        book.setBookCode(code);
        book.setTitle(title);
        book.setWriterName(writer);
        book.setCategory(category);
        book.setTotalCopies(copies);
        saveBooks();
    }

    public void deleteBook(int bookId) throws Exception {
        for (Loan loan : loans) {
            if (loan.getBookId() == bookId) {
                throw new Exception("This book has loans, so it cannot be deleted.");
            }
        }
        books.remove(findBook(bookId));
        saveBooks();
    }

    private void checkBook(int bookId, String code, int copies) throws Exception {
        if (copies < 1) {
            throw new Exception("Total copies must be at least 1.");
        }
        if (copies < getBorrowedCopies(bookId)) {
            throw new Exception("Total copies cannot be less than the borrowed copies.");
        }
        for (Book book : books) {
            if (book.getBookId() != bookId && book.getBookCode().equalsIgnoreCase(code)) {
                throw new Exception("This book code is already used.");
            }
        }
    }

    public void addCustomer(String name, String phone, String email, Date joinDate) throws Exception {
        checkEmail(0, email);
        int newId = 1;
        for (Customer customer : customers) {
            if (customer.getCustomerId() >= newId) {
                newId = customer.getCustomerId() + 1;
            }
        }
        customers.add(new Customer(newId, name, phone, email, joinDate));
        saveCustomers();
    }

    public void updateCustomer(int customerId, String name, String phone, String email,
                               Date joinDate) throws Exception {
        checkEmail(customerId, email);
        Customer customer = findCustomer(customerId);
        customer.setFullName(name);
        customer.setPhone(phone);
        customer.setEmail(email);
        customer.setJoinDate(joinDate);
        saveCustomers();
    }

    public void deleteCustomer(int customerId) throws Exception {
        for (Loan loan : loans) {
            if (loan.getCustomerId() == customerId) {
                throw new Exception("This customer has loans, so the record cannot be deleted.");
            }
        }
        customers.remove(findCustomer(customerId));
        saveCustomers();
    }

    private void checkEmail(int customerId, String email) throws Exception {
        if (!email.contains("@")) {
            throw new Exception("Please type a valid email.");
        }
        for (Customer customer : customers) {
            if (customer.getCustomerId() != customerId
                    && customer.getEmail().equalsIgnoreCase(email)) {
                throw new Exception("This email is already used.");
            }
        }
    }

    public void addLoan(Customer customer, Book book, Date borrowDate, Date dueDate,
                        Date returnDate) throws Exception {
        checkDates(borrowDate, dueDate, returnDate);
        if (returnDate == null && getAvailableCopies(book) < 1) {
            throw new Exception("No copy of this book is available.");
        }
        int newId = 1;
        for (Loan loan : loans) {
            if (loan.getLoanId() >= newId) {
                newId = loan.getLoanId() + 1;
            }
        }
        loans.add(new Loan(newId, customer.getCustomerId(), book.getBookId(),
            borrowDate, dueDate, returnDate));
        saveLoans();
    }

    public void updateLoan(int loanId, Customer customer, Book book, Date borrowDate, Date dueDate,
                           Date returnDate) throws Exception {
        checkDates(borrowDate, dueDate, returnDate);
        Loan loan = findLoan(loanId);

        int available = getAvailableCopies(book);
        if (loan.getBookId() == book.getBookId() && !loan.isReturned()) {
            available++;
        }
        if (returnDate == null && available < 1) {
            throw new Exception("No copy of this book is available.");
        }

        loan.setCustomerId(customer.getCustomerId());
        loan.setBookId(book.getBookId());
        loan.setBorrowDate(borrowDate);
        loan.setDueDate(dueDate);
        loan.setReturnDate(returnDate);
        saveLoans();
    }

    public void deleteLoan(int loanId) throws Exception {
        loans.remove(findLoan(loanId));
        saveLoans();
    }

    private void checkDates(Date borrowDate, Date dueDate, Date returnDate) throws Exception {
        if (dueDate.isBefore(borrowDate)) {
            throw new Exception("Due date cannot be before the borrow date.");
        }
        if (returnDate != null && returnDate.isBefore(borrowDate)) {
            throw new Exception("Return date cannot be before the borrow date.");
        }
    }

    public int countBorrowed() {
        int count = 0;
        for (Loan loan : loans) {
            if (!loan.isReturned()) {
                count++;
            }
        }
        return count;
    }

    public int countOverdue() {
        int count = 0;
        for (Loan loan : loans) {
            if (loan.getStatus().equals("Overdue")) {
                count++;
            }
        }
        return count;
    }

    private void addSampleRecords() throws Exception {
        books.add(new Book(1, "LB-FIC-001", "Pather Panchali", "Bibhutibhushan Bandyopadhyay",
            BookCategory.FICTION, 3));
        books.add(new Book(2, "LB-FIC-002", "Shesher Kobita", "Rabindranath Tagore",
            BookCategory.FICTION, 2));
        books.add(new Book(3, "LB-NF-001", "A Brief History of Time", "Stephen Hawking",
            BookCategory.NON_FICTION, 2));
        books.add(new Book(4, "LB-TXT-001", "Clean Code", "Robert C. Martin",
            BookCategory.TEXTBOOK, 1));
        books.add(new Book(5, "LB-TXT-002", "Effective Java", "Joshua Bloch",
            BookCategory.TEXTBOOK, 4));

        customers.add(new Customer(1, "Tanvir Ahmed", "01822000001",
            "tanvir.ahmed@example.com", new Date(5, 8, 2026)));
        customers.add(new Customer(2, "Maliha Rahman", "01822000002",
            "maliha.rahman@example.com", new Date(6, 9, 2026)));
        customers.add(new Customer(3, "Farhan Islam", "01822000003",
            "farhan.islam@example.com", new Date(7, 10, 2026)));

        loans.add(new Loan(1, 1, 1, new Date(1, 12, 2026), new Date(15, 12, 2026),
            new Date(12, 12, 2026)));
        loans.add(new Loan(2, 2, 4, new Date(2, 12, 2026), new Date(16, 12, 2026), null));
        loans.add(new Loan(3, 3, 5, new Date(15, 12, 2026), new Date(29, 12, 2026), null));
        loans.add(new Loan(4, 1, 3, new Date(17, 12, 2026), new Date(31, 12, 2026), null));

        saveBooks();
        saveCustomers();
        saveLoans();
    }
}

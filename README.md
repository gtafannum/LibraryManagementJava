# Library Management (Java Swing)

A desktop version of my Python library management project. It uses Java Swing and keeps its records in files with object serialization.

## Entities

- `Book`, which also keeps the writer's name
- `Customer`
- `Loan`, the link entity between `Customer` and `Book`

`Date` is my own date class and `BookCategory` is an enum.

## Features

- Three forms: Books, Customers and Loans, opened from the Forms menu
- Add, update and delete on every form, with a JTable showing the records
- A calendar date picker for the join, borrow, due and return dates
- Radio buttons for the book category
- Available copies go down when a book is borrowed and come back when it is returned
- Loans past their due date show as overdue
- A dashboard with totals and a list of loans

## Record files

The `data` folder is created on the first run with a few sample records.

| File | Records |
| --- | --- |
| `data/books.dat` | `Book` objects |
| `data/customers.dat` | `Customer` objects |
| `data/loans.dat` | `Loan` objects |

## How to run

You need JDK 8 or newer. There are no extra libraries.

On Windows, double-click `run.bat`.

From an IDE, open this folder as the project, mark `src` as the source folder and run `librarymanagement.Main`.

## Code layout

| Package | What is inside |
| --- | --- |
| `librarymanagement.model` | `Book`, `Customer`, `Loan`, `Date`, `BookCategory` |
| `librarymanagement.data` | `FileStorage` reads and writes a file, `DataStore` holds the records and the rules |
| `librarymanagement.gui` | The window, menu, forms, dashboard and date picker |

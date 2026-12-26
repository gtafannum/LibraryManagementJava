package librarymanagement.gui;

import librarymanagement.data.DataStore;
import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class MainFrame extends JFrame {

    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);
    private DashboardPanel dashboardPanel;
    private BookPanel bookPanel;
    private CustomerPanel customerPanel;
    private LoanPanel loanPanel;

    public MainFrame(DataStore store) {
        dashboardPanel = new DashboardPanel(store);
        bookPanel = new BookPanel(store);
        customerPanel = new CustomerPanel(store);
        loanPanel = new LoanPanel(store);

        mainPanel.add(dashboardPanel, "Dashboard");
        mainPanel.add(bookPanel, "Books");
        mainPanel.add(customerPanel, "Customers");
        mainPanel.add(loanPanel, "Loans");
        add(mainPanel);

        setJMenuBar(createMenuBar());
        setTitle("Library Management");
        setSize(1280, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private JMenuBar createMenuBar() {
        JMenuItem dashboardItem = new JMenuItem("Dashboard");
        JMenuItem exitItem = new JMenuItem("Exit");
        JMenuItem bookItem = new JMenuItem("Books");
        JMenuItem customerItem = new JMenuItem("Customers");
        JMenuItem loanItem = new JMenuItem("Loans");
        JMenuItem aboutItem = new JMenuItem("About");

        dashboardItem.addActionListener(e -> showPage("Dashboard", dashboardPanel));
        exitItem.addActionListener(e -> System.exit(0));
        bookItem.addActionListener(e -> showPage("Books", bookPanel));
        customerItem.addActionListener(e -> showPage("Customers", customerPanel));
        loanItem.addActionListener(e -> showPage("Loans", loanPanel));
        aboutItem.addActionListener(e -> showAbout());

        JMenu fileMenu = new JMenu("File");
        fileMenu.add(dashboardItem);
        fileMenu.add(exitItem);

        JMenu formsMenu = new JMenu("Forms");
        formsMenu.add(bookItem);
        formsMenu.add(customerItem);
        formsMenu.add(loanItem);

        JMenu helpMenu = new JMenu("Help");
        helpMenu.add(aboutItem);

        JMenuBar menuBar = new JMenuBar();
        menuBar.add(fileMenu);
        menuBar.add(formsMenu);
        menuBar.add(helpMenu);
        return menuBar;
    }

    private void showPage(String name, Page page) {
        page.refresh();
        cardLayout.show(mainPanel, name);
    }

    private void showAbout() {
        JOptionPane.showMessageDialog(this, "Library Management, made with Java Swing.");
    }
}

package librarymanagement.gui;

import librarymanagement.model.Date;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JTextField;

public class DatePicker extends JPanel {

    private JTextField dateField = new JTextField();
    private JButton pickButton = new JButton("Pick");
    private JPopupMenu popup = new JPopupMenu();
    private JLabel monthLabel = new JLabel("", JLabel.CENTER);
    private JPanel daysPanel = new JPanel(new GridLayout(0, 7));

    private Date selectedDate;
    private int shownMonth;
    private int shownYear;

    public DatePicker(boolean optional) {
        setLayout(new BorderLayout());
        setOpaque(false);
        dateField.setEditable(false);
        add(dateField, BorderLayout.CENTER);
        add(pickButton, BorderLayout.EAST);
        pickButton.addActionListener(e -> openCalendar());

        popup.setLayout(new BorderLayout());
        popup.add(createTopPanel(), BorderLayout.NORTH);
        popup.add(daysPanel, BorderLayout.CENTER);
        popup.add(createBottomPanel(optional), BorderLayout.SOUTH);
    }

    public Date getDate() {
        return selectedDate;
    }

    public void setDate(Date date) {
        selectedDate = date;
        if (date == null) {
            dateField.setText("");
        } else {
            dateField.setText(date.toString());
        }
    }

    private JPanel createTopPanel() {
        JButton lastYearButton = new JButton("<<");
        JButton lastMonthButton = new JButton("<");
        JButton nextMonthButton = new JButton(">");
        JButton nextYearButton = new JButton(">>");
        lastYearButton.addActionListener(e -> changeYear(-1));
        lastMonthButton.addActionListener(e -> changeMonth(-1));
        nextMonthButton.addActionListener(e -> changeMonth(1));
        nextYearButton.addActionListener(e -> changeYear(1));

        JPanel leftPanel = new JPanel();
        leftPanel.add(lastYearButton);
        leftPanel.add(lastMonthButton);
        JPanel rightPanel = new JPanel();
        rightPanel.add(nextMonthButton);
        rightPanel.add(nextYearButton);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(monthLabel, BorderLayout.CENTER);
        topPanel.add(rightPanel, BorderLayout.EAST);
        return topPanel;
    }

    private JPanel createBottomPanel(boolean optional) {
        JPanel bottomPanel = new JPanel();
        JButton todayButton = new JButton("Today");
        todayButton.addActionListener(e -> chooseDate(Date.today()));
        bottomPanel.add(todayButton);
        if (optional) {
            JButton noDateButton = new JButton("No date");
            noDateButton.addActionListener(e -> chooseDate(null));
            bottomPanel.add(noDateButton);
        }
        return bottomPanel;
    }

    private void openCalendar() {
        Date startDate = selectedDate;
        if (startDate == null) {
            startDate = Date.today();
        }
        shownMonth = startDate.getMonth();
        shownYear = startDate.getYear();
        showDays();
        popup.show(this, 0, getHeight());
    }

    private void changeYear(int amount) {
        shownYear = shownYear + amount;
        showDays();
    }

    private void changeMonth(int amount) {
        shownMonth = shownMonth + amount;
        if (shownMonth > 12) {
            shownMonth = 1;
            shownYear++;
        }
        if (shownMonth < 1) {
            shownMonth = 12;
            shownYear--;
        }
        showDays();
    }

    private void showDays() {
        LocalDate firstDay = LocalDate.of(shownYear, shownMonth, 1);
        monthLabel.setText(firstDay.getMonth() + " " + shownYear);
        daysPanel.removeAll();

        String[] dayNames = {"Su", "Mo", "Tu", "We", "Th", "Fr", "Sa"};
        for (String name : dayNames) {
            daysPanel.add(new JLabel(name, JLabel.CENTER));
        }

        int emptyBoxes = firstDay.getDayOfWeek().getValue() % 7;
        for (int i = 0; i < emptyBoxes; i++) {
            daysPanel.add(new JLabel(""));
        }

        int totalDays = Date.daysInMonth(shownMonth, shownYear);
        for (int day = 1; day <= totalDays; day++) {
            Date date = new Date(day, shownMonth, shownYear);
            JButton dayButton = new JButton("" + day);
            dayButton.setMargin(new Insets(2, 2, 2, 2));
            dayButton.addActionListener(e -> chooseDate(date));
            daysPanel.add(dayButton);
        }

        for (int i = emptyBoxes + totalDays; i < 42; i++) {
            daysPanel.add(new JLabel(""));
        }

        daysPanel.revalidate();
        daysPanel.repaint();
    }

    private void chooseDate(Date date) {
        setDate(date);
        popup.setVisible(false);
    }
}

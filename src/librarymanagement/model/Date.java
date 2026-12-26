package librarymanagement.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Date implements Serializable {

    private static final long serialVersionUID = 1L;

    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public static Date today() {
        LocalDate now = LocalDate.now();
        return new Date(now.getDayOfMonth(), now.getMonthValue(), now.getYear());
    }

    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }
        if (year % 100 == 0) {
            return false;
        }
        return year % 4 == 0;
    }

    public static int daysInMonth(int month, int year) {
        if (month == 2) {
            if (isLeapYear(year)) {
                return 29;
            }
            return 28;
        }
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            return 30;
        }
        return 31;
    }

    public boolean isBefore(Date other) {
        if (year != other.year) {
            return year < other.year;
        }
        if (month != other.month) {
            return month < other.month;
        }
        return day < other.day;
    }

    public Date plusDays(int days) {
        int newDay = day + days;
        int newMonth = month;
        int newYear = year;
        while (newDay > daysInMonth(newMonth, newYear)) {
            newDay = newDay - daysInMonth(newMonth, newYear);
            newMonth++;
            if (newMonth > 12) {
                newMonth = 1;
                newYear++;
            }
        }
        return new Date(newDay, newMonth, newYear);
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun",
            "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        return day + " " + months[month - 1] + " " + year;
    }
}

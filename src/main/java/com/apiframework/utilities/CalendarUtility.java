package com.apiframework.utilities;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;

/**
 * Calendar Utility - Calendar operations and date manipulations
 */
public class CalendarUtility {

    /**
     * Get day of week for a date
     */
    public static String getDayOfWeek(LocalDate date) {
        return date.getDayOfWeek().toString();
    }

    /**
     * Get day of week number (1=Monday, 7=Sunday)
     */
    public static int getDayOfWeekNumber(LocalDate date) {
        return date.getDayOfWeek().getValue();
    }

    /**
     * Check if date is Monday
     */
    public static boolean isMonday(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.MONDAY;
    }

    /**
     * Check if date is Tuesday
     */
    public static boolean isTuesday(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.TUESDAY;
    }

    /**
     * Check if date is Wednesday
     */
    public static boolean isWednesday(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.WEDNESDAY;
    }

    /**
     * Check if date is Thursday
     */
    public static boolean isThursday(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.THURSDAY;
    }

    /**
     * Check if date is Friday
     */
    public static boolean isFriday(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.FRIDAY;
    }

    /**
     * Check if date is Saturday
     */
    public static boolean isSaturday(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.SATURDAY;
    }

    /**
     * Check if date is Sunday
     */
    public static boolean isSunday(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.SUNDAY;
    }

    /**
     * Check if year is leap year
     */
    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }
        if (year % 100 == 0) {
            return false;
        }
        return year % 4 == 0;
    }

    /**
     * Check if date is in leap year
     */
    public static boolean isLeapYear(LocalDate date) {
        return isLeapYear(date.getYear());
    }

    /**
     * Get last day of month
     */
    public static LocalDate getLastDayOfMonth(LocalDate date) {
        return date.withDayOfMonth(date.getMonth().length(date.isLeapYear()));
    }

    /**
     * Get first day of month
     */
    public static LocalDate getFirstDayOfMonth(LocalDate date) {
        return date.withDayOfMonth(1);
    }

    /**
     * Get last day of month for year and month
     */
    public static LocalDate getLastDayOfMonth(int year, int month) {
        return YearMonth.of(year, month).atEndOfMonth();
    }

    /**
     * Get first day of month for year and month
     */
    public static LocalDate getFirstDayOfMonth(int year, int month) {
        return LocalDate.of(year, month, 1);
    }

    /**
     * Get number of days in month
     */
    public static int getDaysInMonth(LocalDate date) {
        return date.getMonth().length(date.isLeapYear());
    }

    /**
     * Get number of days in month for year and month
     */
    public static int getDaysInMonth(int year, int month) {
        return YearMonth.of(year, month).lengthOfMonth();
    }

    /**
     * Get month name
     */
    public static String getMonthName(LocalDate date) {
        return date.getMonth().toString();
    }

    /**
     * Get month number
     */
    public static int getMonth(LocalDate date) {
        return date.getMonthValue();
    }

    /**
     * Get year
     */
    public static int getYear(LocalDate date) {
        return date.getYear();
    }

    /**
     * Get day of month
     */
    public static int getDayOfMonth(LocalDate date) {
        return date.getDayOfMonth();
    }

    /**
     * Get quarter of year (1-4)
     */
    public static int getQuarter(LocalDate date) {
        return (date.getMonthValue() - 1) / 3 + 1;
    }

    /**
     * Get week of year
     */
    public static int getWeekOfYear(LocalDate date) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(date.getYear(), date.getMonthValue() - 1, date.getDayOfMonth());
        return calendar.get(Calendar.WEEK_OF_YEAR);
    }

    /**
     * Get next day
     */
    public static LocalDate getNextDay(LocalDate date) {
        return date.plusDays(1);
    }

    /**
     * Get previous day
     */
    public static LocalDate getPreviousDay(LocalDate date) {
        return date.minusDays(1);
    }

    /**
     * Get same day next month
     */
    public static LocalDate getSameDayNextMonth(LocalDate date) {
        return date.plusMonths(1);
    }

    /**
     * Get same day previous month
     */
    public static LocalDate getSameDayPreviousMonth(LocalDate date) {
        return date.minusMonths(1);
    }

    /**
     * Get same day next year
     */
    public static LocalDate getSameDayNextYear(LocalDate date) {
        return date.plusYears(1);
    }

    /**
     * Get same day previous year
     */
    public static LocalDate getSameDayPreviousYear(LocalDate date) {
        return date.minusYears(1);
    }

    /**
     * Get next Monday
     */
    public static LocalDate getNextMonday(LocalDate date) {
        return date.plusDays((8 - date.getDayOfWeek().getValue()) % 7).withDayOfMonth(((date.plusDays((8 - date.getDayOfWeek().getValue()) % 7)).getDayOfMonth()));
    }

    /**
     * Check if two dates are same
     */
    public static boolean isSameDate(LocalDate date1, LocalDate date2) {
        return date1.equals(date2);
    }

    /**
     * Check if date is within range
     */
    public static boolean isDateWithinRange(LocalDate date, LocalDate startDate, LocalDate endDate) {
        return !date.isBefore(startDate) && !date.isAfter(endDate);
    }

    /**
     * Get number of working days between two dates (excluding weekends)
     */
    public static long getWorkingDaysBetween(LocalDate startDate, LocalDate endDate) {
        long workingDays = 0;
        LocalDate current = startDate;

        while (!current.isAfter(endDate)) {
            if (!isSaturday(current) && !isSunday(current)) {
                workingDays++;
            }
            current = current.plusDays(1);
        }

        return workingDays;
    }
}


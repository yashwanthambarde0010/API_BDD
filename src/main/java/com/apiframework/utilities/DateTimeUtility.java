package com.apiframework.utilities;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * DateTime Utility - Format, parse, and manipulate dates and times
 */
public class DateTimeUtility {

    private static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";
    private static final String DEFAULT_DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    /**
     * Get current date
     */
    public static Date getCurrentDate() {
        return new Date();
    }

    /**
     * Get current date as LocalDate
     */
    public static LocalDate getCurrentLocalDate() {
        return LocalDate.now();
    }

    /**
     * Get current date and time as LocalDateTime
     */
    public static LocalDateTime getCurrentLocalDateTime() {
        return LocalDateTime.now();
    }

    /**
     * Get current date and time as string
     */
    public static String getCurrentDateTimeAsString() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern(DEFAULT_DATETIME_FORMAT));
    }

    /**
     * Get current date as string
     */
    public static String getCurrentDateAsString() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern(DEFAULT_DATE_FORMAT));
    }

    /**
     * Get current timestamp (milliseconds)
     */
    public static long getCurrentTimestamp() {
        return System.currentTimeMillis();
    }

    /**
     * Format date to string
     */
    public static String formatDate(Date date, String format) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            return sdf.format(date);
        } catch (Exception e) {
            LogUtility.error("Failed to format date: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Format date with default format
     */
    public static String formatDate(Date date) {
        return formatDate(date, DEFAULT_DATE_FORMAT);
    }

    /**
     * Format LocalDate to string
     */
    public static String formatLocalDate(LocalDate date, String format) {
        try {
            return date.format(DateTimeFormatter.ofPattern(format));
        } catch (Exception e) {
            LogUtility.error("Failed to format LocalDate: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Format LocalDateTime to string
     */
    public static String formatLocalDateTime(LocalDateTime dateTime, String format) {
        try {
            return dateTime.format(DateTimeFormatter.ofPattern(format));
        } catch (Exception e) {
            LogUtility.error("Failed to format LocalDateTime: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Parse string to Date
     */
    public static Date parseStringToDate(String dateString, String format) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            return sdf.parse(dateString);
        } catch (ParseException e) {
            LogUtility.error("Failed to parse date string: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Parse string to LocalDate
     */
    public static LocalDate parseStringToLocalDate(String dateString, String format) {
        try {
            return LocalDate.parse(dateString, DateTimeFormatter.ofPattern(format));
        } catch (Exception e) {
            LogUtility.error("Failed to parse string to LocalDate: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Parse string to LocalDateTime
     */
    public static LocalDateTime parseStringToLocalDateTime(String dateTimeString, String format) {
        try {
            return LocalDateTime.parse(dateTimeString, DateTimeFormatter.ofPattern(format));
        } catch (Exception e) {
            LogUtility.error("Failed to parse string to LocalDateTime: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Add days to date
     */
    public static Date addDays(Date date, int days) {
        long timeInMillis = date.getTime();
        return new Date(timeInMillis + (days * 86400000L));
    }

    /**
     * Add days to LocalDate
     */
    public static LocalDate addDaysToLocalDate(LocalDate date, int days) {
        return date.plusDays(days);
    }

    /**
     * Subtract days from date
     */
    public static Date subtractDays(Date date, int days) {
        return addDays(date, -days);
    }

    /**
     * Subtract days from LocalDate
     */
    public static LocalDate subtractDaysFromLocalDate(LocalDate date, int days) {
        return date.minusDays(days);
    }

    /**
     * Get difference in days
     */
    public static long getDifferenceInDays(Date date1, Date date2) {
        long diffInMillis = Math.abs(date2.getTime() - date1.getTime());
        return diffInMillis / (24 * 60 * 60 * 1000);
    }

    /**
     * Get difference in days between LocalDates
     */
    public static long getDifferenceInDays(LocalDate date1, LocalDate date2) {
        return Math.abs(java.time.temporal.ChronoUnit.DAYS.between(date1, date2));
    }

    /**
     * Convert Date to LocalDate
     */
    public static LocalDate convertDateToLocalDate(Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    /**
     * Convert LocalDate to Date
     */
    public static Date convertLocalDateToDate(LocalDate localDate) {
        return java.sql.Date.valueOf(localDate);
    }

    /**
     * Convert LocalDateTime to Date
     */
    public static Date convertLocalDateTimeToDate(LocalDateTime localDateTime) {
        return java.sql.Timestamp.valueOf(localDateTime);
    }

    /**
     * Check if date is in past
     */
    public static boolean isDateInPast(LocalDate date) {
        return date.isBefore(LocalDate.now());
    }

    /**
     * Check if date is in future
     */
    public static boolean isDateInFuture(LocalDate date) {
        return date.isAfter(LocalDate.now());
    }

    /**
     * Get date from timestamp
     */
    public static Date getDateFromTimestamp(long timestamp) {
        return new Date(timestamp);
    }

    /**
     * Get timestamp from date
     */
    public static long getTimestampFromDate(Date date) {
        return date.getTime();
    }

    /**
     * Get current moment in ISO 8601 format
     */
    public static String getCurrentISO8601DateTime() {
        return ZonedDateTime.now(ZoneId.of("UTC")).format(DateTimeFormatter.ISO_INSTANT);
    }
}


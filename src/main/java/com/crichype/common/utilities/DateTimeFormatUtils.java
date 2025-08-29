package com.crichype.common.utilities;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import static com.crichype.common.constants.Constants.DATETIMEPATTERN;

@Component
public class DateTimeFormatUtils {

    @Value("${default-date-time-format-pattern}")
    private String defaultDateTimeFormatPattern;

    @Value("${default-date-format-pattern}")
    private String defaultDateFormatPattern;

    public String formatDate(String inputDate, String inputFormat, String outputFormat){

        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern(inputFormat);
        LocalDate localDate = LocalDate.parse(inputDate, inputFormatter);

        return localDate.format(formatDateTime(defaultDateFormatPattern, outputFormat));

    }

    public String formatDateTime(String inputDateTime, String inputFormat, String outputFormat) {

        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern(inputFormat);
        LocalDateTime localDateTime = LocalDateTime.parse(inputDateTime, inputFormatter);

        return localDateTime.format(formatDateTime(defaultDateTimeFormatPattern, outputFormat));

    }

    public DateTimeFormatter formatDateTime(String defaultDateTimePattern, String outputFormat) {

        return outputFormat.isEmpty() ? DateTimeFormatter.ofPattern(defaultDateTimePattern) : DateTimeFormatter.ofPattern(outputFormat);

    }

    public String formatDate(Timestamp date, String format) {
        SimpleDateFormat formatter = new SimpleDateFormat(format);
        return formatter.format(date);
    }

    public Date getCurrentDate() {
        return Date.from(ZonedDateTime.now(ZoneId.systemDefault()).toInstant());
    }

    public String formatCurrentDateTime() {
        Date currentDate = Date.from(ZonedDateTime.now(ZoneId.systemDefault()).toInstant());
        SimpleDateFormat dateFormat = new SimpleDateFormat(DATETIMEPATTERN);
        return dateFormat.format(currentDate);
    }
    public String formatCurrentDateTime(String dateTimeFormat) {
        Date currentDate = Date.from(ZonedDateTime.now(ZoneId.systemDefault()).toInstant());
        SimpleDateFormat dateFormat = new SimpleDateFormat(dateTimeFormat);
        return dateFormat.format(currentDate);
    }

    public String getZoneIdCurrentDateTime(String zone) {
        Date currentDate = Date.from(ZonedDateTime.now(ZoneId.of(zone)).toInstant());
        SimpleDateFormat dateFormat = new SimpleDateFormat(DATETIMEPATTERN);
        return dateFormat.format(currentDate);
    }

    public String getZoneIdCurrentDateTime(String zone, String dateTimeFormat) {
        Date currentDate = Date.from(ZonedDateTime.now(ZoneId.of(zone)).toInstant());
        SimpleDateFormat dateFormat = new SimpleDateFormat(dateTimeFormat);
        return dateFormat.format(currentDate);
    }

    public static Timestamp getCurrentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }

}
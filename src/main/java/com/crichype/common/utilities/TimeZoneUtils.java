package com.crichype.common.utilities;

import java.time.*;
import java.time.format.DateTimeFormatter;

import com.crichype.logging.component.logging.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.crichype.common.constants.Constants;

@Component
public class TimeZoneUtils {

    private Logger log;

    public TimeZoneUtils(Logger log) {
        this.log = log;
    }


    @Value("${common-time-zone}")
    private String commonTimeZone;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Constants.DATETIMEPATTERN);

    public LocalDateTime calculateDestinationTimeByHours(String sourceZoneId, String destinationZoneId,
                                                         int hours) {

        LocalDateTime sourceLocalDateTime = LocalDateTime.now(ZoneId.of(sourceZoneId));
        // Convert local date and time to application time
        ZonedDateTime sourceZonedDateTime = ZonedDateTime.of(sourceLocalDateTime, ZoneId.of(sourceZoneId));
        //Addition of time
        ZonedDateTime applicationZonedDateTime = sourceZonedDateTime.plusHours(hours).withZoneSameInstant(ZoneId.of(commonTimeZone));

        return LocalDateTime.ofInstant(applicationZonedDateTime.toInstant(),
                ZoneId.of(destinationZoneId));

    }

    public LocalDateTime convertToLocalTimeZone(String localZoneId) {

        ZonedDateTime applicationDateTime = ZonedDateTime.now(ZoneId.of(commonTimeZone));
        LocalDateTime localDateTime = null;
        try {
            // Convert to local time zone
            ZonedDateTime localZonedDateTime = applicationDateTime.withZoneSameInstant(ZoneId.of(localZoneId));
            localDateTime = localZonedDateTime.toLocalDateTime();
        } catch (Exception e) {
            log.error("An error occurred: ", e);
        }

        return localDateTime;

    }

    /*
    Input time format should be yyyy-MM-ddTHH:mm:ss
    e.g., 2024-01-31T08:30:00
     */
    public String calculateTimeDifference(String sourceZoneId, String destinationZoneId,
                                          LocalDateTime sourceDateTime, LocalDateTime destinationDateTime) {

        LocalDateTime sourceLocalDateTime = sourceDateTime.atZone(ZoneId.of(sourceZoneId)).toLocalDateTime();
        LocalDateTime destinationLocalDateTime = destinationDateTime.atZone(ZoneId.of(destinationZoneId)).toLocalDateTime();

        ZonedDateTime sourceZonedDateTime = ZonedDateTime.of(sourceLocalDateTime, ZoneId.of(String.valueOf(sourceZoneId)));
        ZonedDateTime destinationZonedDateTime = ZonedDateTime.of(destinationLocalDateTime, ZoneId.of(String.valueOf(destinationZoneId)));

        ZonedDateTime sourceApplicationZonedDateTime = sourceZonedDateTime.withZoneSameInstant(ZoneId.of(commonTimeZone));
        ZonedDateTime destinationApplicationZonedDateTime = destinationZonedDateTime.withZoneSameInstant(ZoneId.of(commonTimeZone));

        Duration duration = Duration.between(sourceApplicationZonedDateTime, destinationApplicationZonedDateTime);

        return "Time difference: " + duration.toDays() + " days, " +
                duration.toHoursPart() + " hours, " +
                duration.toMinutesPart() + " minutes, " +
                duration.toSecondsPart() + " seconds.";

    }

    public LocalDateTime convertToCommonTimeZone(String localZoneId) {

        // Get current local date and time in the specified time zone
        LocalDateTime localDateTime = LocalDateTime.now(ZoneId.of(localZoneId));
        // Convert local date and time to application time
        ZonedDateTime localZonedDateTime = ZonedDateTime.of(localDateTime, ZoneId.of(localZoneId));

        return localZonedDateTime.withZoneSameInstant(ZoneId.of(commonTimeZone)).toLocalDateTime();

    }

    public String convertDateTimeToString(LocalDateTime localDateTime) {

        return localDateTime.format(formatter);

    }

    public LocalDateTime convertStringToLocalDateTime(String dateTime) {

        return LocalDateTime.parse(dateTime, formatter);

    }

}
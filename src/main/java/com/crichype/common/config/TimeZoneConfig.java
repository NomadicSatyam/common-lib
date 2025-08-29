package com.crichype.common.config;

import java.util.TimeZone;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

import static com.crichype.common.constants.Constants.APPLICATION_DEFAULT_TIMEZONE;


@Configuration
public class TimeZoneConfig {

    @PostConstruct
    public void setDefaultTimeZone() {
        TimeZone.setDefault(TimeZone.getTimeZone(APPLICATION_DEFAULT_TIMEZONE));
    }
}
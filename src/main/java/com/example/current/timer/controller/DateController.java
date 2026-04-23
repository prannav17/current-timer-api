package com.example.current.timer.controller;

import org.springframework.web.bind.annotation.*;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DateController {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    @GetMapping("/current")
    public Map<String, String> getCurrentDateTime() {
        return Map.of("dateTime", LocalDateTime.now().format(FORMATTER));
    }

    @GetMapping("/current/{zone}")
    public Map<String, String> getDateTimeByZone(@PathVariable String zone) {
        ZonedDateTime zdt = ZonedDateTime.now(ZoneId.of(zone));

        return Map.of(
                "zone", zone,
                "dateTime", zdt.format(FORMATTER)
        );
    }
}
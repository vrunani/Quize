package com.jfsd.quize;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class QuizeApplication {

    // FIX: Render/Docker servers run in UTC, but teachers type start/end times in IST.
    // LocalDateTime.now() on the server was 5h30m behind, so tests looked "not started"
    // (or stayed "live" 5h30m after they ended). Force the JVM to India time.
    @PostConstruct
    public void init() {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
    }

    public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
        SpringApplication.run(QuizeApplication.class, args);
    }
}

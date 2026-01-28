package com.example.smartparking.util;

import java.time.Duration;
import java.time.LocalDateTime;

public class PriceCalculator {

    public static double calculate(LocalDateTime start, LocalDateTime end) {
        long hours = Duration.between(start, end).toHours();
        return Math.max(hours, 1) * 50;
    }
}

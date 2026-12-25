package com.astrophotoplanner.astrophotoplanner.service;
import java.time.LocalDate;

public class AstronomyService {

    public double calculateMoonIllumination(LocalDate date) {

        LocalDate knownNewMoon = LocalDate.of(2000, 1, 6);

        long days = java.time.temporal.ChronoUnit.DAYS
                .between(knownNewMoon, date);

        double lunarCycle = 29.530588853;

        double moonAge = days % lunarCycle;

        double phase = moonAge / lunarCycle;

        return (1 - Math.cos(2 * Math.PI * phase)) / 2 * 100;
    }

    public double calculateDarknessHours(
            double astronomicalDusk,
            double astronomicalDawn) {

        return astronomicalDawn - astronomicalDusk;
    }
}

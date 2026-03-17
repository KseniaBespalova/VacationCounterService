package ru.netology.qa.services;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VacationCounterServiceTest {

    @Test
    void shouldCalculateThreeVacationMonths() {
        VacationCounterService service = new VacationCounterService();

        // income = 10_000, expenses = 3_000, threshold = 20_000
        int actual = service.calculate(10_000, 3_000, 20_000);
        int expected = 3;

        assertEquals(expected, actual);
    }

    @Test
    void shouldCalculateTwoVacationMonths() {
        VacationCounterService service = new VacationCounterService();

        // income = 100_000, expenses = 60_000, threshold = 150_000
        int actual = service.calculate(100_000, 60_000, 150_000);
        int expected = 2;

        assertEquals(expected, actual);
    }
}
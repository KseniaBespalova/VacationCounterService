package ru.netology.qa.services;

public class Main {
    public static void main(String[] args) {
        VacationCounterService service = new VacationCounterService();

        // Тест 1:
        System.out.println("Тест 1: income=10 000, expenses=3 000, threshold=20 000");
        int result1 = service.calculate(10_000, 3_000, 20_000);
        System.out.println("Ожидаемый результат: 3 месяца отдыха");
        System.out.println("Фактический результат: " + result1 + " месяцев отдыха");
        System.out.println(result1 == 3 ? "+ Тест пройден успешно" : "- Тест не пройден");

        // Тест 2:
        System.out.println("Тест 2: income=100 000, expenses=60 000, threshold=150 000");
        int result2 = service.calculate(100_000, 60_000, 150_000);
        System.out.println("Ожидаемый результат: 2 месяца отдыха");
        System.out.println("Фактический результат: " + result2 + " месяцев отдыха");
        System.out.println(result2 == 2 ? "+ Тест пройден успешно" : "- Тест не пройден");
    }
}

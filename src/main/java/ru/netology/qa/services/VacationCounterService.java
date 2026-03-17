package ru.netology.qa.services;

public class VacationCounterService {
    public int calculate(int income, int expenses, int threshold) {
        int vacationMonths = 0; // счётчик месяцев отдыха
        int money = 0; // количество денег на счету

        for (int month = 1; month <= 12; month++) {
            if (money >= threshold) {
                // Месяц отдыха
                vacationMonths++;
                money -= expenses; // обязательные траты
                money = money / 3; // траты на отдых — остаток уменьшается в 3 раза
            } else {
                // Месяц работы
                money += income; // заработок
                money -= expenses; // обязательные траты
            }
        }
        return vacationMonths;
    }
}

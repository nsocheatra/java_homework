package kh.cstad.homework.ex2;

import java.time.LocalDate;

public class Ex2App {
    public static void main(String[] args) {
        Food food = new Food();
        food.name = "Corn";
        food.price = 2;
        food.expiredAt = LocalDate.of(2025, 12, 25);

        food.canEat();
        long totalDaysExpired = food.totalDays();
        System.out.println("Expired Days : " + totalDaysExpired);

    }
}

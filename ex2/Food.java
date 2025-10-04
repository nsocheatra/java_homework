package kh.cstad.homework.ex2;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Food {
    String name;
    double price;
    LocalDate expiredAt;

    public long totalDays() {
        LocalDate today = LocalDate.now();

        return ChronoUnit.DAYS.between(today, expiredAt);
    }

    public void canEat() {
        LocalDate today = LocalDate.now();
        if (today.isBefore(expiredAt) || today.isEqual(expiredAt)) {
            System.out.println("You can eat!!");
        } else {
            System.out.println("You cannot eat!!");
        }

    }

}

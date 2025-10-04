package kh.cstad.homework.ex7;

public class Ex7App {
    public static void main(String[] args) {
        Teacher t1 = new Teacher();
        t1.name = "Socheatra";
        t1.baseSalary = 3000;
        t1.overTime = 35;
        t1.ratePerHour = 15;

        t1.getSalary();

    }
}

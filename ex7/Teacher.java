package kh.cstad.homework.ex7;

public class Teacher {
    String name;
    double baseSalary;
    int overTime;
    double ratePerHour;


    public void getSalary() {
        double salary = baseSalary + (overTime * ratePerHour);
        System.out.println("Teacher : "+name);
        System.out.println("Salary : " + salary+"$");
    }
}

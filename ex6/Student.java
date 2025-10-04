package kh.cstad.homework.ex6;

public class Student {
    String name;
    double java;
    double cpp;
    double js;


    public Student(String name, double java, double cpp, double js) {
        this.name = name;
        this.java = java;
        this.cpp = cpp;
        this.js = js;
    }

    public String grade() {
        if (averageScore() >= 50) {
            return "Passed";
        } else {
            return "Failed";
        }
    }

    public double averageScore() {
        return totalScore() / 3;
    }

    public double totalScore() {
        return java + cpp + js;
    }

    public void displayInfo() {
        System.out.println("Name : " + name);
        System.out.println("Total Score : " + totalScore());
        System.out.println("Average Score : " + averageScore());
        System.out.println("Result : " + grade());
    }
}

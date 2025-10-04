package kh.cstad.homework.ex1;

public class Ex1App {
    public static void main(String[] args) {
        Triangle triangle = new Triangle();
        triangle.base = 6;
        triangle.height = 10;
        double result = triangle.findArea();
        System.out.println(result);
    }
}

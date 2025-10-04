package kh.cstad.homework.ex5;

public class Ex5App {
    public static void main(String[] args) {
        Product product = new Product(1,"Coke",10,true);
        Product product2 = new Product(2,"Banana",1000,true);

        product.displayInfo();
        product2.displayInfo();
    }
}

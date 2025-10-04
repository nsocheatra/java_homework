package kh.cstad.homework.ex5;

public class Product {
    int id;
    String name;
    int qty;
    boolean status;

    public Product(int id, String name, int qty, boolean status) {
        this.id = id;
        this.name = name;
        this.qty = qty;
        this.status = status;
    }

    public void displayInfo() {
        if (qty > 0 && status) {
            System.out.println("ID : " + id);
            System.out.println("Name : " + name);
            System.out.println("QTY : " + qty);
        } else {
            System.out.printf("Product : %d is not available\n", id);
        }
    }
}

package kh.cstad.homework.ex4;

import java.util.UUID;

public class Ex4App {
    public static void main(String[] args) {
        Invoice invoice = new Invoice(UUID.randomUUID().toString(),20,1000);
        double result = invoice.getTotalAmount();
        System.out.println("Hey!, You must pay : " + result + "$");
    }
}

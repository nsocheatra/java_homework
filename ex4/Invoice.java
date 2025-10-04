package kh.cstad.homework.ex4;

import java.time.LocalDate;

public class Invoice {
    String invoiceNUmber;
    LocalDate invoiceDate;
    double discount;
    double amount;

    public Invoice(String invoiceNUmber, double discount, double amount) {
        this.invoiceNUmber = invoiceNUmber;
        this.discount = discount;
        this.amount = amount;
    }

    public double getTotalAmount(){
        return amount  * ((100-discount) /100);
    }

}

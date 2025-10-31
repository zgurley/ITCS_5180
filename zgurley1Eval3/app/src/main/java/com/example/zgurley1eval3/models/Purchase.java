package com.example.zgurley1eval3.models;

// Purchase.java
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

public class Purchase  implements Serializable {
    Date purchaseDate;
    ArrayList<Item> items;

    double purchaseAmount;

    public Purchase() {
    }

    public Purchase(Date purchaseDate, ArrayList<Item> items) {
        this.purchaseDate = purchaseDate;
        this.items = items;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(Date purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public void setItems(ArrayList<Item> items) {
        this.items = items;
    }

    public double getPurchaseAmount() {
        return purchaseAmount;
    }

    public void setPurchaseAmount(double purchaseAmount) {this.purchaseAmount = purchaseAmount;}
}

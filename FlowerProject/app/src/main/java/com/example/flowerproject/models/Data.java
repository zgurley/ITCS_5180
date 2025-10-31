package com.example.flowerproject.models;

import com.example.flowerproject.R;

import java.util.ArrayList;

public class Data {

    private static ArrayList<Flower> flowerList = new ArrayList<>();

    public static ArrayList getFlowers() {
        return flowerList;
    }

    public static void setupFlowerList(ArrayList list) {
        list.add(new Flower("Blue Flower", R.drawable.blue_flower));
        list.add(new Flower("Pink Flower", R.drawable.orange_flower));
        list.add(new Flower("Orange Flower", R.drawable.pink_flower));
        list.add(new Flower("White Flower", R.drawable.white_flower));
    }
}

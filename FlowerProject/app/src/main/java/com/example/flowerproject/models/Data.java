package com.example.flowerproject.models;

import com.example.flowerproject.R;

import java.util.ArrayList;

public class Data {

    private static ArrayList<Flower> flowerList = new ArrayList<>();

    public static ArrayList getFlowers() {
        return flowerList;
    }

    public static void setupFlowerList(ArrayList list) {
        list.add(new Flower("Blue Flower", R.drawable.blue_flower, "This is a blue flower commonly found in the SouthEastern part of the USA"));
        list.add(new Flower("Pink Flower", R.drawable.pink_flower, "This is a pink flower, commonly found in the eastern parts of Japan"));
        list.add(new Flower("Orange Flower", R.drawable.orange_flower, "This is an orange flower, commonly found in the western parts of the USA"));
        list.add(new Flower("White Flower", R.drawable.white_flower, "This is a white flower, commonly found in the Caribbean Islands"));
    }
}

package com.example.flowerproject.models;

import android.media.Image;

import java.io.Serializable;

public class Flower implements Serializable {
    String name;
    int imageResourceId;

    public Flower() {

    }

    public Flower(String name, int imageResourceId) {
        this.name = name;
        this.imageResourceId = imageResourceId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }

    public void setImageResourceId(int imageResourceId) {
        this.imageResourceId = imageResourceId;
    }

    @Override
    public String toString() {
        return "Flower{" +
                "name='" + name + '\'' +
                ", imageResourceId=" + imageResourceId +
                '}';
    }
}

package com.example.flowerproject.models;

import android.media.Image;

import java.io.Serializable;

public class Flower implements Serializable {
    String name;
    int imageResourceId;

    String description;

    public Flower() {

    }

    public Flower(String name, int imageResourceId, String description) {
        this.name = name;
        this.imageResourceId = imageResourceId;
        this.description = description;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImageResourceId(int imageResourceId) {
        this.imageResourceId = imageResourceId;
    }

    @Override
    public String toString() {
        return "Flower{" +
                "name='" + name + '\'' +
                ", imageResourceId=" + imageResourceId +
                ", description='" + description + '\'' +
                '}';
    }
}

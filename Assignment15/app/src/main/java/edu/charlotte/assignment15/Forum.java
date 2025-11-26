package edu.charlotte.assignment15;

import java.util.ArrayList;

public class Forum {
    String title, creatorID, creatorName, description, date, formID;


    ArrayList<String> likedUsers = new ArrayList<>();

    public Forum() {

    }
    public Forum(String title, String creatorID, String creatorName, String description, String date, String formID) {
        this.title = title;
        this.creatorID = creatorID;
        this.creatorName = creatorName;
        this.description = description;
        this.date = date;
        this.formID = formID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCreatorID() {
        return creatorID;
    }

    public void setCreatorID(String creatorID) {
        this.creatorID = creatorID;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getFormID() {
        return formID;
    }

    public void setFormID(String formID) {
        this.formID = formID;
    }

    public String getCreatorName() {
        return creatorName;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }

    public ArrayList<String> getLikedUsers() {
        return likedUsers;
    }

    public void setLikedUsers(ArrayList<String> likedUsers) {
        this.likedUsers = likedUsers;
    }

    @Override
    public String toString() {
        return "Forum{" +
                "title='" + title + '\'' +
                ", creatorID='" + creatorID + '\'' +
                ", description='" + description + '\'' +
                ", date='" + date + '\'' +
                ", formID='" + formID + '\'' +
                '}';
    }
}

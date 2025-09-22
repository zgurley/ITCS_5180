package edu.uncc.assignment06;

import androidx.annotation.Nullable;

import java.io.Serializable;
import java.util.Date;

public class Task implements Serializable {
    private String name;
    private String date;
    private String sortDate;



    private String priority;

    public Task() {
    }

    public Task(String name, String date, String priority, String sortDate) {
        this.name = name;
        this.date = date;
        this.priority = priority;
        this.sortDate = sortDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getSortDate() {
        return sortDate;
    }

    public void setSortDate(String sortDate) {
        this.sortDate = sortDate;
    }
}

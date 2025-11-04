package edu.uncc.assignment06;

import androidx.annotation.Nullable;

import java.io.Serializable;
import java.util.Date;

public class Task implements Serializable {
    private String name;
    private Date date;



    private String priority;

    public Task() {
    }

    public Task(String name, Date date, String priority) {
        this.name = name;
        this.date = date;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

}

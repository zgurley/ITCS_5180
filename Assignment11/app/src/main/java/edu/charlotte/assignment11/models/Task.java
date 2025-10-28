package edu.charlotte.assignment11.models;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "tasks")
public class Task implements Serializable {
    @PrimaryKey(autoGenerate = true)
    public long id;

    @ColumnInfo
    public String category;

    @ColumnInfo
    public String name;
    @ColumnInfo
    public String priority;
    @ColumnInfo
    public int priorityInt;

    public Task() {
    }

    public Task(String category, String priority, String name, int priorityInt) {
        this.category = category;
        this.priority = priority;
        this.name = name;
        this.priorityInt = priorityInt;

    }

    public Task(long id, String category, String name, String priority, int priorityInt) {
        this.id = id;
        this.category = category;
        this.name = name;
        this.priority = priority;
        this.priorityInt = priorityInt;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public int getPriorityInt() {
        return priorityInt;
    }

    public void setPriorityInt(int priorityInt) {
        this.priorityInt = priorityInt;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", category='" + category + '\'' +
                ", name='" + name + '\'' +
                ", priority=" + priority +
                ", priority int=" + priorityInt +
                '}';
    }
}

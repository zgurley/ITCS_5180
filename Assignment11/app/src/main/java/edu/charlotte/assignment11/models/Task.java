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
    public Priority priority;

    public Task() {
    }

    public Task(String category, Priority priority, String name) {
        this.category = category;
        this.priority = priority;
        this.name = name;

    }

    public Task(long id, String category, String name, Priority priority) {
        this.id = id;
        this.category = category;
        this.name = name;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", category='" + category + '\'' +
                ", name='" + name + '\'' +
                ", priority=" + priority +
                '}';
    }
}

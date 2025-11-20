package edu.charlotte.assignment14.models;

import java.io.Serializable;

public class Task implements Serializable {
    String name, category, id;
    Priority priority;

    public Task() {
    }

    public Task(String name, String category, Priority priority) {
        this.name = name;
        this.category = category;
        this.priority = priority;
    }

    public Task(String id, String name, String category, Priority priority) {
        this.name = name;
        this.category = category;
        this.priority = priority;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Task{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", id='" + id + '\'' +
                ", priority=" + priority +
                '}';
    }
}

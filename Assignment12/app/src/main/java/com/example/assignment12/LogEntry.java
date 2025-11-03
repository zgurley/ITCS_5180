package com.example.assignment12;

import android.util.Log;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.Date;


@Entity(tableName = "entries")
public class LogEntry implements Serializable {
    @PrimaryKey(autoGenerate = true)
    public long id;

    @ColumnInfo
    public String dateStr;



    @ColumnInfo
    public String name;
    @ColumnInfo
    public double sleepHours;
    @ColumnInfo
    public int sleepQuality;
    @ColumnInfo
    public double exerciseHrs;

    @ColumnInfo
    public double weight;

    public LogEntry(long id, String dateStr, String name, double sleepHours, int sleepQuality, double exerciseHrs, double weight) {
        this.id = id;
        this.dateStr = dateStr;
        this.name = name;
        this.sleepHours = sleepHours;
        this.exerciseHrs = exerciseHrs;
        this.weight = weight;
        this.sleepQuality = sleepQuality;
    }


    public LogEntry(String dateStr, String name, double sleepHours, int sleepQuality, double exerciseHrs, double weight) {
        this.dateStr = dateStr;
        this.name = name;
        this.sleepHours = sleepHours;
        this.exerciseHrs = exerciseHrs;
        this.weight = weight;
        this.sleepQuality = sleepQuality;
    }

    public LogEntry(){}


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDateStr() {
        return dateStr;
    }

    public void setDateStr(String dateStr) {
        this.dateStr = dateStr;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSleepHours() {
        return sleepHours;
    }

    public void setSleepHours(double sleepHours) {
        this.sleepHours = sleepHours;
    }

    public double getSleepQuality() {
        return sleepQuality;
    }

    public void setSleepQuality(int sleepQuality) {
        this.sleepQuality = sleepQuality;
    }

    public double getExerciseHrs() {
        return exerciseHrs;
    }

    public void setExerciseHrs(double exerciseHrs) {
        this.exerciseHrs = exerciseHrs;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "LogEntry{" +
                "id=" + id +
                ", dateStr='" + dateStr + '\'' +
                ", name='" + name + '\'' +
                ", sleepHours=" + sleepHours +
                ", exerciseHrs=" + exerciseHrs +
                ", weight=" + weight +
                '}';
    }
}

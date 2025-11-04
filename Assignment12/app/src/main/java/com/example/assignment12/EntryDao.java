package com.example.assignment12;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface EntryDao {

    @Query("SELECT * from entries")
    List<LogEntry> getAll();

    @Query("SELECT * from entries WHERE id = :id limit 1")
    LogEntry findById(long id);


    @Update
    void update(LogEntry logEntry);

    @Insert
    void insertAll(LogEntry... logEntry);

    @Delete
    void delete(LogEntry logEntry);


}

package edu.charlotte.assignment11.models;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface TaskDao {

    @Query("SELECT * from tasks")
    List<Task> getAll();

    @Query("SELECT * from tasks WHERE id = :id limit 1")
    Task findById(long id);

    @Query("SELECT * FROM tasks ORDER BY priorityInt ASC")
    List<Task> sortASC();

    @Query("SELECT * FROM tasks ORDER BY priorityInt DESC")
    List<Task> sortDESC();


    @Update
    void update(Task task);

    @Insert
    void insertAll(Task... tasks);

    @Delete
    void delete(Task task);

}

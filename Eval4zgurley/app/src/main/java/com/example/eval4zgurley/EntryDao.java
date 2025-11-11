package com.example.eval4zgurley;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface EntryDao {
    @Query("SELECT * from entries")
    List<PlaylistEntry> getAll();



    @Query("SELECT * from entries WHERE id = :id limit 1")
    PlaylistEntry findById(long id);


    @Update
    void update(PlaylistEntry playlistEntry);

    @Insert
    void insertAll(PlaylistEntry... playlistEntry);

    @Delete
    void delete(PlaylistEntry playlistEntry);
}

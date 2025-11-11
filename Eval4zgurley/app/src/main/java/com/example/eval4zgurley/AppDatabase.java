package com.example.eval4zgurley;


import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {PlaylistEntry.class}, version=1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract EntryDao entryDao();
}

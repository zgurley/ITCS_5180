package com.example.assignment12;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;


@Database(entities = {LogEntry.class}, version=1)
public abstract class AppDatabase  extends RoomDatabase {

    public abstract EntryDao entryDao();
}

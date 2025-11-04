package com.example.assignment12;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import com.example.assignment12.fragments.AddLogFragment;
import com.example.assignment12.fragments.EntryDetailsFragment;
import com.example.assignment12.fragments.MainFragment;
import com.example.assignment12.fragments.MetricsFragment;
import com.example.assignment12.fragments.SelectDateFragment;
import com.example.assignment12.fragments.SelectExcerciseHrsFragment;
import com.example.assignment12.fragments.SelectSleepHrsFragment;
import com.example.assignment12.fragments.SelectSleepQualityFragment;

import java.util.Date;

public class MainActivity extends AppCompatActivity implements MainFragment.EntryListener,
        AddLogFragment.AddLogListener, SelectDateFragment.SelectDateListener, SelectSleepHrsFragment.SelectSleepHrsListener,
        SelectSleepQualityFragment.SelectSleepQualityListener, SelectExcerciseHrsFragment.SelectExcerciseHrsListener,
        MetricsFragment.MetricsListener {


    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = Room.databaseBuilder(this, AppDatabase.class, "task.db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();


        db.entryDao().insertAll(new LogEntry("2025/11/05", "Log 2", 8.0, 5, 9.0, 150), new LogEntry("2025/11/07", "Log 3", 4.0, 2, 1.0, 155));
        getSupportFragmentManager().beginTransaction().replace(R.id.main, new MainFragment()).commit();
    }



    // Main Fragment Methods
    @Override
    public void goToEntryDetails(LogEntry logEntry) {

        /*
        getSupportFragmentManager().beginTransaction().replace(R.id.main, EntryDetailsFragment.newInstance(logEntry))
                .addToBackStack(null)
                .commit();

         */

        getSupportFragmentManager().beginTransaction().replace(R.id.main, new MetricsFragment())
                .addToBackStack(null).commit();
    }

    @Override
    public void deleteEntry(LogEntry logEntry) {
        db.entryDao().delete(logEntry);

    }

    @Override
    public void goToAddLog() {
        getSupportFragmentManager().beginTransaction().replace(R.id.main, new AddLogFragment(), "AddLogFragment")
                .addToBackStack(null).commit();
    }


    // Add Log Fragment Methods
    @Override
    public void goToSelectDate() {
        getSupportFragmentManager().beginTransaction().replace(R.id.main, new SelectDateFragment())
                .addToBackStack(null).commit();
    }

    @Override
    public void goToSelectSleepHrs() {
        getSupportFragmentManager().beginTransaction().replace(R.id.main, new SelectSleepHrsFragment())
                .addToBackStack(null).commit();
    }

    @Override
    public void goToSelectSleepQuality() {
        getSupportFragmentManager().beginTransaction().replace(R.id.main, new SelectSleepQualityFragment())
                .addToBackStack(null).commit();
    }

    @Override
    public void goToSelectExcerciseHrs() {
        getSupportFragmentManager().beginTransaction().replace(R.id.main, new SelectExcerciseHrsFragment())
                .addToBackStack(null).commit();
    }

    @Override
    public void cancel() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitSleepQuality(int sleepQuality) {
        AddLogFragment addLogFragment = (AddLogFragment) getSupportFragmentManager().findFragmentByTag("AddLogFragment");

        if (addLogFragment != null) {
            addLogFragment.setSleepQuality(sleepQuality);
        }
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitSleepHrs(double sleepHrs) {
        AddLogFragment addLogFragment = (AddLogFragment) getSupportFragmentManager().findFragmentByTag("AddLogFragment");

        if (addLogFragment != null) {
            addLogFragment.setSleepHrs(sleepHrs);
        }
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitExcerciseHrs(double excerciseHrs) {
        AddLogFragment addLogFragment = (AddLogFragment) getSupportFragmentManager().findFragmentByTag("AddLogFragment");

        if (addLogFragment != null) {
            addLogFragment.setExcerciseHrs(excerciseHrs);
        }
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitDate(Date date) {
        AddLogFragment addLogFragment = (AddLogFragment) getSupportFragmentManager().findFragmentByTag("AddLogFragment");

        if (addLogFragment != null) {
            addLogFragment.setDate(date);
            Log.d("TAG", "SubmitDate: " + date);
        }
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitLog(LogEntry logEntry) {
        db.entryDao().insertAll(logEntry);
        getSupportFragmentManager().beginTransaction().replace(R.id.main, new MainFragment())
                .commit();
    }
}
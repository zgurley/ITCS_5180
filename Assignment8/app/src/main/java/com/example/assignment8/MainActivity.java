package com.example.assignment8;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Comparator;

import com.example.assignment8.fragments.AddTaskFragment;
import com.example.assignment8.fragments.TaskDetailsFragment;
import com.example.assignment8.fragments.TasksFragment;
import com.example.assignment8.models.Data;
import com.example.assignment8.models.Task;

public class MainActivity extends AppCompatActivity implements TasksFragment.TasksListener, TaskDetailsFragment.FragmentDetailsListener {
    private ArrayList<Task> mTasks = new ArrayList<>();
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
        mTasks.addAll(Data.sampleTestTasks); //adding for testing


            getSupportFragmentManager().beginTransaction()
                    .add(R.id.main, new TasksFragment())
                    .commit();


    }

    @Override
    public ArrayList<Task> getAllTasks() {
        return mTasks;
    }

    @Override
    public void gotoAddTask() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new AddTaskFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void gotoTaskDetails(Task task) {

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, TaskDetailsFragment.newInstance(task))
                .addToBackStack(null)
                .commit();


    }
    @Override
    public void clearAllTask() {
        mTasks.clear();
    }

    @Override
    public void goBack() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void deleteTask(Task task) {
        mTasks.remove(task);
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void sortAscending() {
        mTasks.sort(new Comparator<Task>() {
            @Override
            public int compare(Task o1, Task o2) {
                return o1.getPriority() - o2.getPriority();
            }
        });
    }

    @Override
    public void sortDescending() {
        mTasks.sort(new Comparator<Task>() {
            @Override
            public int compare(Task o1, Task o2) {
                return (o1.getPriority() - o2.getPriority()) * -1;
            }
        });
    }


}
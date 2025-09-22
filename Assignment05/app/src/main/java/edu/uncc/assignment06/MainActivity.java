package edu.uncc.assignment06;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;

public class MainActivity extends AppCompatActivity implements TasksFragment.TaskListener, CreateTaskFragment.CreateTaskListener, SelectTaskDateFragment.SelectTaskDateListener {

    public ArrayList<Task> taskList = new ArrayList<Task>();
    public Integer index = null;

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

        getSupportFragmentManager().beginTransaction().add(R.id.main, TasksFragment.newInstance(taskList)).commit();
    }

    @Override
    public void goToCreateTask() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new CreateTaskFragment(), "create task")
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void deleteTask() {
        if (!taskList.isEmpty() && (index != null)) {
            taskList.remove((int) index);
            if (index > 0) {
                index--;
            }else {
                index = 0;
            }
        }
    }

    @Override
    public void goToNextTask() {
        if (!taskList.isEmpty() && (index != null) ) {
            if (index == taskList.size() - 1) {
                index = 0;
            } else {
                index = index + 1;
            }

        }
    }

    @Override
    public void goToPreviousTask() {
        if (!taskList.isEmpty() && (index != null) ) {
            if (index == 0) {
                index = taskList.size() - 1;
            } else {
                index = index - 1;
            }

        }
    }

    @Override
    public ArrayList<Task> getList() {
        return taskList;
    }

    @Override
    public int getIndex() {
        return (int) index;
    }

    @Override
    public void createTask(Task task) {
        taskList.add(task);
        updateList();
        index = 0; // pointing to most recent task
        getSupportFragmentManager().popBackStack();

    }

    @Override
    public void goToSelectTaskDate() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SelectTaskDateFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void cancelCreateTask() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void cancelSelectDate() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitSelectDate(Date date, String sortDate) {

        CreateTaskFragment createTaskFragment = (CreateTaskFragment) getSupportFragmentManager().findFragmentByTag("create task");
        if (createTaskFragment != null) {
            createTaskFragment.setDate(date, sortDate);
            getSupportFragmentManager().popBackStack();
        }
    }

    public void updateList() {
        Collections.sort(taskList, new Comparator<Task>() {
            @Override
            public int compare(Task t1, Task t2) {
                return t1.getDate().compareTo(t2.getDate()); // Compare Date objects
            }
        });
    }


}
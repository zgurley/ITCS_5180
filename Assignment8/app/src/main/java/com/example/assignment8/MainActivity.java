package com.example.assignment8;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Comparator;

import com.example.assignment8.fragments.AddTaskFragment;
import com.example.assignment8.fragments.SelectCategoryFragment;
import com.example.assignment8.fragments.SelectPriorityFragment;
import com.example.assignment8.fragments.TaskDetailsFragment;
import com.example.assignment8.fragments.TasksFragment;
import com.example.assignment8.models.Data;
import com.example.assignment8.models.Task;

public class MainActivity extends AppCompatActivity implements TasksFragment.TasksListener, TaskDetailsFragment.FragmentDetailsListener, AddTaskFragment.AddTaskListener, SelectPriorityFragment.PriorityFragmentListener, SelectCategoryFragment.SelectCategoryFragmentListener {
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
                .replace(R.id.main, new AddTaskFragment(),"AddTask")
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


    @Override
    public void goToCategory() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SelectCategoryFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void goToPriority() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SelectPriorityFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void submitTask(Task task) {
        mTasks.add(task);

        getSupportFragmentManager().popBackStack();
    }


    @Override
    public void submitPriority(String priorityStr, int priority) {
        AddTaskFragment addTaskFragment = (AddTaskFragment) getSupportFragmentManager().findFragmentByTag("AddTask");

        if (addTaskFragment != null) {
            Log.d("TEST", "Fragment found, updating task priority");
            addTaskFragment.updateTaskPriority(priorityStr, priority);
        }
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void cancelPriority() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitCategory(String category) {
        AddTaskFragment addTaskFragment = (AddTaskFragment) getSupportFragmentManager().findFragmentByTag("AddTask");

        if (addTaskFragment != null) {
            addTaskFragment.updateTaskCategory(category);
        }
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void cancelCategory() {
        getSupportFragmentManager().popBackStack();
    }
}
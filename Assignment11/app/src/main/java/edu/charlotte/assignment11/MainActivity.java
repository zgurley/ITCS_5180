package edu.charlotte.assignment11;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.ArrayList;

import edu.charlotte.assignment11.fragments.AddTaskFragment;
import edu.charlotte.assignment11.fragments.SelectCategoryFragment;
import edu.charlotte.assignment11.fragments.SelectPriorityFragment;
import edu.charlotte.assignment11.fragments.TaskDetailsFragment;
import edu.charlotte.assignment11.fragments.TasksFragment;
import edu.charlotte.assignment11.models.AppDatabase;
import edu.charlotte.assignment11.models.Data;
import edu.charlotte.assignment11.models.Priority;
import edu.charlotte.assignment11.models.Task;

public class MainActivity extends AppCompatActivity implements SelectPriorityFragment.SelectPriorityListener, SelectCategoryFragment.SelectCategoryListener,
        AddTaskFragment.AddTaskListener, TasksFragment.TasksListener, TaskDetailsFragment.TaskDetailsListener {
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




        String[] dataList = Data.categories;
        Priority[] priorityList = Data.priorities;


        ///*
        db.taskDao().insertAll(new Task(dataList[0], priorityList[0].getName(), "Clean the clothes", priorityList[0].getLevel()),
                new Task(dataList[1], priorityList[1].getName(), "Fold the clothes", priorityList[1].getLevel()),
                new Task(dataList[2], priorityList[2].getName(), "Burn the clothes", priorityList[2].getLevel()));


         //*/
        Log.d("TAG", "onCreate: " + db.taskDao().getAll());

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new TasksFragment())
                .commit();


    }

    @Override
    public void onCategorySelected(String category) {
        AddTaskFragment addTaskFragment = (AddTaskFragment) getSupportFragmentManager().findFragmentByTag("addTaskFragment");
        if (addTaskFragment != null) {
            addTaskFragment.setSelectedCategory(category);
        }
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void onPrioritySelected(Priority priority) {
        AddTaskFragment addTaskFragment = (AddTaskFragment) getSupportFragmentManager().findFragmentByTag("addTaskFragment");
        if (addTaskFragment != null) {
            addTaskFragment.setSelectedPriority(priority);
        }
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void gotoSelectPriority() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SelectPriorityFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void gotoSelectCategory() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SelectCategoryFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void onTaskAdded(Task task) {
        db.taskDao().insertAll(task);
        getSupportFragmentManager().popBackStack();

    }

    @Override
    public void onTaskDeleted(Task task) {
        db.taskDao().delete(task);
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void onCancelSelection() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public ArrayList<Task> getAllTasks() {
        return null;
    }

    @Override
    public void gotoAddTask() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new AddTaskFragment(), "addTaskFragment")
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

    }

    @Override
    public void deleteTask(Task task) {

    }

    @Override
    public void sortAscending() {

    }

    @Override
    public void sortDescending() {

    }
}
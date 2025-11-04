package edu.charlotte.evaluation02.activities;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;

import edu.charlotte.evaluation02.R;
import edu.charlotte.evaluation02.fragments.CreateTaskFragment;
import edu.charlotte.evaluation02.fragments.SelectCategoryFragment;
import edu.charlotte.evaluation02.fragments.SelectEndDateFragment;
import edu.charlotte.evaluation02.fragments.SelectPriorityFragment;
import edu.charlotte.evaluation02.fragments.SelectStartDateFragment;

public class CreateTaskActivity extends AppCompatActivity implements CreateTaskFragment.CreateTaskListener, SelectPriorityFragment.PriorityListener, SelectCategoryFragment.CategoryListener, SelectStartDateFragment.SelectStartDateListener, SelectEndDateFragment.SelectEndDateListener {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_task);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new CreateTaskFragment(),"CreateTaskFragment")
                .addToBackStack(null).commit();
    }

    @Override
    public void goToPriority() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SelectPriorityFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void goToCategory() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SelectCategoryFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void goToStartDate() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SelectStartDateFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void goToEndDate() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SelectEndDateFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void cancelPriority() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitPriority(String priority) {

        CreateTaskFragment createTaskFragment = (CreateTaskFragment) getSupportFragmentManager()
                .findFragmentByTag("CreateTaskFragment");
        if (createTaskFragment != null) {
            createTaskFragment.setPriority(priority);
            getSupportFragmentManager().popBackStack();
        }

    }

    @Override
    public void cancelCategory() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitCategory(String category) {
        CreateTaskFragment createTaskFragment = (CreateTaskFragment) getSupportFragmentManager()
                .findFragmentByTag("CreateTaskFragment");
        if (createTaskFragment != null) {
            createTaskFragment.setCategory(category);
            getSupportFragmentManager().popBackStack();
        }
    }

    @Override
    public void cancelStartDate() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitStartDate(Date calendarDate) {
        CreateTaskFragment createTaskFragment = (CreateTaskFragment) getSupportFragmentManager()
                .findFragmentByTag("CreateTaskFragment");
        if (createTaskFragment != null) {
            createTaskFragment.setStartDate(calendarDate);
            getSupportFragmentManager().popBackStack();
        }
    }

    @Override
    public void cancelEndDate() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitEndDate(Date calendarDate) {
        CreateTaskFragment createTaskFragment = (CreateTaskFragment) getSupportFragmentManager()
                .findFragmentByTag("CreateTaskFragment");
        if (createTaskFragment != null) {
            createTaskFragment.setEndDate(calendarDate);
            getSupportFragmentManager().popBackStack();
        }
    }
}
package edu.charlotte.taskstabapp;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;

import edu.charlotte.taskstabapp.models.DataStore;
import edu.charlotte.taskstabapp.models.Task;

public class MainActivity extends AppCompatActivity implements TasksFragment.TaskFragmentListener {
    //Tasks pre-populated from DataStore
    ArrayList<Task> mTasks = DataStore.getTasks();
    ViewPager2 viewPager;
    ViewPagerAdapter viewPagerAdapter;
    TabLayout tabLayout;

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

        Log.d("demo", "onCreate: " + DataStore.getTasks());


        viewPager = findViewById(R.id.viewPager);
        viewPagerAdapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(viewPagerAdapter);

        tabLayout = findViewById(R.id.tabLayout);

        new TabLayoutMediator(tabLayout, viewPager, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int i) {
                if (i == 0) {
                    tab.setText("LOW");
                } else if (i == 1) {
                    tab.setText("MEDIUM");
                } else if (i == 2) {
                    tab.setText("HIGH");
                } else if (i == 3) {
                    tab.setText("ALL");
                }

            }
        }).attach();




//        getSupportFragmentManager().beginTransaction()
//                .replace(R.id.main, new TasksFragment()).commit();
    }

    @Override
    public void nextTask() {

    }

    @Override
    public void previousTask() {

    }

    @Override
    public void deleteTask() {

    }

    public class ViewPagerAdapter extends FragmentStateAdapter {

        public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            ArrayList<Task> tasks = new ArrayList<>();
            String keyword;
            if (position == 0){
                keyword = "LOW";
            } else if (position == 1){
                keyword = "MEDIUM";
            } else if (position == 2){
                keyword = "HIGH";
            } else {
                keyword = "ALL";
                tasks.addAll(mTasks);
            }

            for (int t = 0; t < mTasks.size(); t++) {
                if (mTasks.get(t).getPriority().equals(keyword)) {
                    tasks.add(mTasks.get(t));
                }
            }

            return TasksFragment.newInstance(tasks);
        }

        @Override
        public int getItemCount() {
            return 4;
        }
    }
}
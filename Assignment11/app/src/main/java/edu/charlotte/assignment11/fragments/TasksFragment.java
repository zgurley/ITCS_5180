package edu.charlotte.assignment11.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.List;

import edu.charlotte.assignment11.R;
import edu.charlotte.assignment11.databinding.FragmentTasksBinding;
import edu.charlotte.assignment11.databinding.TaskListItemBinding;
import edu.charlotte.assignment11.models.AppDatabase;
import edu.charlotte.assignment11.models.Task;

public class TasksFragment extends Fragment {
    public TasksFragment() {
        // Required empty public constructor
    }

    RecyclerView recyclerView;
    private List<Task> mTasks;
    FragmentTasksBinding binding;
    AppDatabase db;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        db = Room.databaseBuilder(getContext(), AppDatabase.class, "task.db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTasksBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    TaskAdapter taskAdapter;
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mTasks = db.taskDao().getAll();

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        taskAdapter = new TaskAdapter();
        recyclerView.setAdapter(taskAdapter);



        binding.buttonAddNew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoAddTask();
            }
        });

        binding.buttonClearAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for (Task t : mTasks) {
                    db.taskDao().delete(t);
                }
                mTasks.clear();
                taskAdapter.notifyDataSetChanged();
            }
        });

        binding.imageViewSortAsc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mTasks = db.taskDao().sortASC();
                binding.textViewSortIndicator.setText("Sort ASC");
                taskAdapter.notifyDataSetChanged();
            }
        });

        binding.imageViewSortDesc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mTasks = db.taskDao().sortDESC();
                binding.textViewSortIndicator.setText("Sort DESC");
                taskAdapter.notifyDataSetChanged();
            }
        });
    }

    TasksListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof TasksListener) {
            mListener = (TasksListener) context;
        } else {
            throw new RuntimeException(context.toString() + " must implement TasksListener");
        }
    }

    public interface TasksListener{
        ArrayList<Task> getAllTasks();
        void gotoAddTask();
        void gotoTaskDetails(Task task);
        void clearAllTask();
        void deleteTask(Task task);

        void sortAscending();
        void sortDescending();
    }


    class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {



        @NonNull
        @Override
        public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            TaskListItemBinding binding = TaskListItemBinding.inflate(getLayoutInflater(), parent,false);
            return new TaskViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
            Task task = mTasks.get(position);
            holder.setupUI(task);
        }

        @Override
        public int getItemCount() {
            return mTasks.size();
        }

        class TaskViewHolder extends RecyclerView.ViewHolder {
            TaskListItemBinding mBinding;
            public TaskViewHolder(TaskListItemBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }


            public void setupUI(Task task) {
                mBinding.textViewName.setText(task.getName());
                mBinding.textViewCategory.setText(task.getCategory());
                //mBinding.textViewPriority.setText(String.valueOf(task.getPriority()));
                mBinding.textViewPriority.setText(task.getPriority());

                mBinding.imageView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        //mListener.deleteTask(task);
                        db.taskDao().delete(task);
                        mTasks = db.taskDao().getAll();
                        taskAdapter.notifyDataSetChanged();
                    }
                });

                mBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.gotoTaskDetails(task);
                    }
                });


            }
        }
    }
}
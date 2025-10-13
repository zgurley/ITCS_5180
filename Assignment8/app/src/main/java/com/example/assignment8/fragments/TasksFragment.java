package com.example.assignment8.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

import com.example.assignment8.TaskAdapater;
import com.example.assignment8.databinding.FragmentTasksBinding;
import com.example.assignment8.models.Task;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link TasksFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class TasksFragment extends Fragment {
    RecyclerView recyclerView;
    private ArrayList<Task> mTasks = new ArrayList<>();
    FragmentTasksBinding binding;
    //TaskAdapater taskAdapater;

    public TasksFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentTasksBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mTasks = mListener.getAllTasks();

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        //taskAdapater = new TaskAdapater(mTasks, this);
        //recyclerView.setAdapter(taskAdapater);


        binding.buttonClearAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.clearAllTask();
                //taskAdapater.notifyDataSetChanged();
            }
        });

        binding.buttonAddNew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoAddTask();
            }
        });

    }

    TasksListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (TasksListener) context;
    }

    //TODO: The interface for the TasksFragment
    public interface TasksListener{
        ArrayList<Task> getAllTasks();
        void gotoAddTask();
        void gotoTaskDetails(Task task);
        void clearAllTask();
        void deleteTask(Task task);
    }

    class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {


        @NonNull
        @Override
        public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

            return null;
        }

        @Override
        public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {

        }

        @Override
        public int getItemCount() {
            return 0;
        }

        class TaskViewHolder extends RecyclerView.ViewHolder {

            public TaskViewHolder(@NonNull View itemView) {
                super(itemView);
            }
        }
    }

    /*
    class TaskAdapter extends RecyclerView.Adapter<TaskAdapater.TaskViewHolder> {


        //TaskAdapater.TaskAdapterListener mListener;


        @NonNull
        @Override
        public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            //View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.task_list_item, parent, false);
            //return new TaskAdapater.TaskViewHolder(view, mListener);

            //FragmentTasksBinding tasksBinding = FragmentTasksBinding.inflate(getLayoutInflater(), parent, false);


            return new TaskViewHolder(tasksBinding);
        }

        @Override
        public void onBindViewHolder(@NonNull TaskAdapater.TaskViewHolder holder, int position) {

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
           FragmentTasksBinding mBinding;

            public TaskViewHolder(FragmentTasksBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void setupUI(Task task) {
                mBinding.
            }
        }
    }
    */

}
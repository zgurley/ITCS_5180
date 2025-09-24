package edu.charlotte.taskstabapp;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import edu.charlotte.taskstabapp.databinding.FragmentTasksBinding;
import edu.charlotte.taskstabapp.models.Task;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link TasksFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class TasksFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM_LIST = "ARG_PARAM_LIST";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private Task mParam_task;
    private ArrayList<Task> mList;

    FragmentTasksBinding binding;
    private int index = 0;

    public TasksFragment() {
        // Required empty public constructor
    }


    public static TasksFragment newInstance(ArrayList<Task> tasks) {
        TasksFragment fragment = new TasksFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM_LIST, tasks);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mList = (ArrayList<Task>) getArguments().getSerializable(ARG_PARAM_LIST);
        }

        if (!mList.isEmpty()) {
            Collections.sort(mList, new Comparator<Task>() {
                @Override
                public int compare(Task t1, Task t2) {
                    return t1.getDate().compareTo(t2.getDate()); // Compare Date objects
                }
            });
        }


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
        displayCard();

        // Next Task Button
        binding.imageViewNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!mList.isEmpty()) {
                    if (index == mList.size() - 1) {
                        index = 0;
                    } else {
                        index = index + 1;
                    }

                }

                displayCard();
            }
        });

        // Previous Task Button
        binding.imageViewPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!mList.isEmpty()) {
                    if (index == 0) {
                        index = mList.size() - 1;
                    } else {
                        index = index - 1;
                    }

                }

                displayCard();
            }
        });

        // Delete Task Button


    }

    TaskFragmentListener mListener;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (TaskFragmentListener) context;
    }

    public interface TaskFragmentListener {
        void nextTask();
        void previousTask();
        void deleteTask();
    }

    private void displayCard() {
        if (!mList.isEmpty()) {
            Task task = mList.get(index);
            binding.textViewTaskDate.setText(task.getDate().toString());
            binding.textViewTaskName.setText(task.getTitle());
            binding.textViewTaskPriority.setText(task.getPriority());
            binding.textViewTaskOutOf.setText("Task " + (index+1) + " out of " + mList.size());
            binding.textViewTasksCount.setText("This category has " + mList.size() + " tasks");
        }
    }
}
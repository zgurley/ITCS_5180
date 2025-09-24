package edu.charlotte.taskstabapp;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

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

        displayCard();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentTasksBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


//    TaskFragmentListener mListener;
//    @Override
//    public void onAttach(@NonNull Context context) {
//        super.onAttach(context);
//        mListener = (TaskFragmentListener) context;
//    }

    public interface TaskFragmentListener {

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
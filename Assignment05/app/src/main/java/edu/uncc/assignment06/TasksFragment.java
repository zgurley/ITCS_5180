package edu.uncc.assignment06;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

import edu.uncc.assignment06.databinding.FragmentTasksBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link TasksFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class TasksFragment extends Fragment {


    SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());
    private static final String ARG_PARAM_Task = "task";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public static TasksFragment newInstance(ArrayList param1) {
        TasksFragment fragment = new TasksFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM_Task, param1);
        fragment.setArguments(args);
        return fragment;
    }

    public TasksFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    FragmentTasksBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTasksBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getActivity().setTitle("Tasks");

        updateCard();

        binding.buttonCreateTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mListener.goToCreateTask();
            }
        });

        binding.imageViewPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mListener.goToPreviousTask();
                updateCard();
            }
        });

        binding.imageViewNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mListener.goToNextTask();
                updateCard();
            }
        });

        binding.imageViewDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mListener.deleteTask();
                updateCard();
            }
        });
    }

    public void updateCard() {


        ArrayList taskList = mListener.getList();
        if (taskList.isEmpty()) {
            binding.cardViewTask.setVisibility(View.INVISIBLE);
            binding.textViewTasksCount.setText("You have 0 tasks");
        } else {
            binding.cardViewTask.setVisibility(View.VISIBLE);
            binding.textViewTasksCount.setText("You have " + taskList.size() + " tasks");

            Task currentTask = (Task) taskList.get(mListener.getIndex());

            binding.textViewTaskName.setText(currentTask.getName());
            Date currentDate = currentTask.getDate();
            binding.textViewTaskDate.setText(sdf.format(currentDate));
            binding.textViewTaskPriority.setText(currentTask.getPriority());

            binding.textViewTaskOutOf.setText("Task " + (mListener.getIndex() + 1) + " of " + taskList.size());
        }
    }

    TaskListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (TaskListener) context;
    }

    public interface TaskListener {
        void goToCreateTask();
        void deleteTask();
        void goToNextTask();
        void goToPreviousTask();

        ArrayList<Task> getList();
        int getIndex();
    }
}
package com.example.assignment8.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.assignment8.R;
import com.example.assignment8.databinding.FragmentAddTaskBinding;
import com.example.assignment8.models.Task;

import java.util.ArrayList;


/**
 * A simple {@link Fragment} subclass.
 * Use the {@link AddTaskFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class AddTaskFragment extends Fragment {

   FragmentAddTaskBinding binding;
   Task mTask;




    public AddTaskFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentAddTaskBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);




        binding.buttonSelectCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                mListener.goToCategory();
            }
        });

        binding.buttonSelectPriority.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                mListener.goToPriority();
            }
        });

        binding.buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("Test", "onClick: " + mTask.getName());

                if (binding.editTextName.getText().toString().isEmpty()) {
                    Toast.makeText(getContext(), "Please enter a name for your task", Toast.LENGTH_SHORT).show();
                } else {
                    mTask.setName(binding.editTextName.getText().toString());
                }

                if (mTask.getPriorityStr() == null) {
                    Toast.makeText(getContext(), "Please select a priority for your task", Toast.LENGTH_SHORT).show();
                }

                if (mTask.getCategory() == null) {
                    Toast.makeText(getContext(), "Please select a category for your task", Toast.LENGTH_SHORT).show();
                }

                if (!binding.editTextName.getText().toString().isEmpty() && !(mTask.getPriorityStr() == null) && !(mTask.getCategory() == null)) {
                    mListener.submitTask(mTask);
                }




            }
        });

        
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mTask != null) {
            binding.textViewPriority.setText(mTask.getPriorityStr());
            binding.textViewCategory.setText(mTask.getCategory());
        }

    }

    public void updateTaskPriority(String priorityStr, int priority) {
        Log.d("AddTaskFragment", "updateTaskPriority called with: " + priorityStr + " (" + priority + ")");
        if (binding == null) {
            Log.e("AddTaskFragment", "binding is null!");
        }

        if (mTask != null) {
            mTask.setPriority(priority);
            mTask.setPriorityStr(priorityStr);

        } else {
            mTask = new Task();
            mTask.setPriority(priority);
            mTask.setPriorityStr(priorityStr);
        }
    }

    public void updateTaskCategory(String category) {
        if (binding == null) {
            Log.e("AddTaskFragment", "binding is null!");
        }

        if (mTask != null) {
            mTask.setCategory(category);

        } else {
            mTask = new Task();
            mTask.setCategory(category);
        }
    }

    AddTaskListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (AddTaskListener) context;
    }

    public interface AddTaskListener {
        void goToCategory();
        void goToPriority();
        void submitTask(Task task);

    }
}
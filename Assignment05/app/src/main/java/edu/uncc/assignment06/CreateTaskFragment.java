package edu.uncc.assignment06;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.Toast;

import java.util.Date;

import edu.uncc.assignment06.databinding.FragmentCreateTaskBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CreateTaskFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CreateTaskFragment extends Fragment {

    String date = "N/A";
    String sortDate;

    public CreateTaskFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    FragmentCreateTaskBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentCreateTaskBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getActivity().setTitle("Create Task");

        binding.buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = binding.editTextTaskName.getText().toString();
                binding.textViewDate.setText(date);
                date = binding.textViewDate.getText().toString();

                String priority = "";

                int radioOption = binding.radioGroup.getCheckedRadioButtonId();
                if (radioOption != -1) {
                    RadioButton selectedButton = binding.radioGroup.findViewById(radioOption);
                    priority = selectedButton.getText().toString();
                } else {
                    Toast.makeText(getActivity(), "Please select the task priority", Toast.LENGTH_SHORT).show();
                }

                if (name.isBlank()) {
                    Toast.makeText(getActivity(), "Please enter the task name", Toast.LENGTH_SHORT).show();
                }

                if (date.isBlank() || (date.equals("N/A"))) {
                    Toast.makeText(getActivity(), "Please select the date for your task", Toast.LENGTH_SHORT).show();
                }

                if(!name.isBlank() && !date.isBlank() && !(date.equals("N/A")) && !priority.isBlank()) {
                    Task task = new Task(name, date, priority, sortDate);
                    mListener.createTask(task);
                }
            }
        });

        binding.buttonSetDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mListener.goToSelectTaskDate();
            }
        });

        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mListener.cancelCreateTask();
            }
        });





    }

    @Override
    public void onResume() {
        super.onResume();
        binding.textViewDate.setText(date);
    }

    public void setDate(String date, String sortDate){
        this.date = date;
        this.sortDate = sortDate;
    }
    CreateTaskListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (CreateTaskListener) context;
    }

    public interface CreateTaskListener {
        void createTask(Task task);
        void goToSelectTaskDate();
        void cancelCreateTask();

    }
}
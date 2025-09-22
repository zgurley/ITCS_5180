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

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import edu.uncc.assignment06.databinding.FragmentCreateTaskBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CreateTaskFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CreateTaskFragment extends Fragment {

    Date date;
    String sortDate;

    SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());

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
                if (date != null) {
                    binding.textViewDate.setText(sdf.format(date));
//                    date.toString();
                }


//                date = binding.textViewDate.getText().toString();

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

                if (date == null) {
                    Toast.makeText(getActivity(), "Please select the date for your task", Toast.LENGTH_SHORT).show();
                }

                if(!name.isBlank() && !(date == null) && !priority.isBlank()) {
                    Task task = new Task(name, date, priority);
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
        if (date != null) {
            binding.textViewDate.setText(sdf.format(date));
        }

    }

    public void setDate(Date date, String sortDate){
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
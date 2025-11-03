package com.example.assignment12.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.assignment12.LogEntry;
import com.example.assignment12.databinding.FragmentAddLogBinding;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link AddLogFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class AddLogFragment extends Fragment {
    FragmentAddLogBinding binding;


    private static final String ARG_PARAM_LOGENTRY = "ARG_PARAM_LOGENTRY";
    private LogEntry mLogEntry;

    private Date date;
    private Double sleepHrs;
    private Integer sleepQuality;
    private Double excerciseHrs;

    private Double weight;
    private String name;


    public void setDate(Date date) {
        this.date = date;
    }

    public void setSleepHrs(double sleepHrs) {
        this.sleepHrs = sleepHrs;
    }

    public void setSleepQuality(int sleepQuality) {
        this.sleepQuality = sleepQuality;
    }

    public void setExcerciseHrs(double excerciseHrs) {
        this.excerciseHrs = excerciseHrs;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public AddLogFragment() {
        // Required empty public constructor
    }


    public static AddLogFragment newInstance(LogEntry logEntry) {
        AddLogFragment fragment = new AddLogFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM_LOGENTRY, logEntry);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mLogEntry = (LogEntry) getArguments().getSerializable(ARG_PARAM_LOGENTRY);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentAddLogBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);





        // Set up all buttons
        binding.buttonSelectDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goToSelectDate();
            }
        });

        binding.buttonSelectSleepHrs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goToSelectSleepHrs();
            }
        });

        binding.buttonSelectSleepQuality.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goToSelectSleepQuality();
            }
        });

        binding.buttonSelectExcerciseHrs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goToSelectExcerciseHrs();
            }
        });

        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.cancel();
            }
        });

        binding.buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                name = binding.editTextText.getText().toString();
                weight = Double.parseDouble(binding.editTextNumberDecimal.getText().toString());

                if (date == null) {
                    Toast.makeText(getActivity(), "Select Date !!", Toast.LENGTH_SHORT).show();
                } else if (sleepHrs == null) {
                    Toast.makeText(getActivity(), "Select Sleep Hours !!", Toast.LENGTH_SHORT).show();
                } else if (sleepQuality == null) {
                    Toast.makeText(getActivity(), "Select Sleep Quality !!", Toast.LENGTH_SHORT).show();
                } else if (excerciseHrs == null) {
                    Toast.makeText(getActivity(), "Select Excercise Hours !!", Toast.LENGTH_SHORT).show();
                } else if (name == null) {
                    Toast.makeText(getActivity(), "Enter Name !!", Toast.LENGTH_SHORT).show();
                } else if (weight == null) {
                    Toast.makeText(getActivity(), "Enter Weight !!", Toast.LENGTH_SHORT).show();
                } else {

                    SimpleDateFormat dbFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                    String dateString = dbFormat.format(date);
                    Log.d("TAG", "AddLogFragmentSubmit: " + dateString);
                    mListener.submitLog(new LogEntry(dateString, name, sleepHrs, sleepQuality, excerciseHrs, weight));
                }
            }
        });


    }


    AddLogListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (AddLogListener) context;
    }

    public interface AddLogListener {
        void goToSelectDate();
        void goToSelectSleepHrs();
        void goToSelectSleepQuality();
        void goToSelectExcerciseHrs();
        void cancel();
        void submitLog(LogEntry logEntry);
    }
}
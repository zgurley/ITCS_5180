package com.example.assignment12.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.assignment12.LogEntry;
import com.example.assignment12.databinding.FragmentAddLogBinding;

import java.util.Date;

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
    private double sleepHrs;
    private int sleepQuality;
    private double excerciseHrs;

    private String weight;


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

    public void setWeight(String weight) {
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
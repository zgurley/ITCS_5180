package com.example.assignment12.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.assignment12.LogEntry;
import com.example.assignment12.R;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link EntryDetailsFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class EntryDetailsFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM_LOGENTRY = "ARG_PARAM_LOGENTRY";

    // TODO: Rename and change types of parameters
    private LogEntry mLogEntry;

    public EntryDetailsFragment() {
        // Required empty public constructor
    }


    public static EntryDetailsFragment newInstance(LogEntry logEntry) {
        EntryDetailsFragment fragment = new EntryDetailsFragment();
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
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_entry_details, container, false);
    }
}
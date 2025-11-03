package com.example.assignment12.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.example.assignment12.R;
import com.example.assignment12.databinding.FragmentSelectExcerciseHrsBinding;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link SelectExcerciseHrsFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class SelectExcerciseHrsFragment extends Fragment {
    double excerciseHrs;
    FragmentSelectExcerciseHrsBinding binding;
    ArrayList<Double> data = new ArrayList<>();
    ArrayAdapter<Double> adapter;
    ListView listView;


    public SelectExcerciseHrsFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        for (double i = 0.0; i < 15.5; i += 0.5) {
            data.add(i);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSelectExcerciseHrsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, data);
        binding.listView.setAdapter(adapter);

        binding.listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                mListener.submitExcerciseHrs(data.get(position));
            }
        });

        binding.buttonSelectExcerciseHrsCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.cancel();
            }
        });
    }

    SelectExcerciseHrsListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (SelectExcerciseHrsListener) context;
    }

    public interface SelectExcerciseHrsListener {
        void cancel();
        void submitExcerciseHrs(double excerciseHrs);
    }
}
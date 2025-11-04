package com.example.flowerproject.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.flowerproject.databinding.FragmentFlowerDetailsBinding;
import com.example.flowerproject.models.Flower;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FlowerDetailsFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FlowerDetailsFragment extends Fragment {

    private static final String ARG_FLOWER = "ARG_FLOWER";

    FragmentFlowerDetailsBinding binding;
    private Flower flower;

    public FlowerDetailsFragment() {
        // Required empty public constructor
    }

    public static FlowerDetailsFragment newInstance(Flower flower) {
        FlowerDetailsFragment fragment = new FlowerDetailsFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_FLOWER, flower);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            flower = (Flower) getArguments().getSerializable(ARG_FLOWER);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentFlowerDetailsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.imageViewFlowerImage.setImageResource(flower.getImageResourceId());
        binding.textViewFlowerDescription.setText(flower.getDescription());
        binding.textViewFlowerDetailName.setText(flower.getName());

        binding.buttonReturnToList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.returnToList();
            }
        });
    }

    FlowerDetailsListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (FlowerDetailsListener) context;
    }

    public interface FlowerDetailsListener {
        void returnToList();

    }
}
package edu.charlotte.assignment15.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import edu.charlotte.assignment15.databinding.FragmentCreateForumBinding;

public class CreateForumFragment extends Fragment {

    public CreateForumFragment() {
        // Required empty public constructor
    }

    FragmentCreateForumBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCreateForumBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }
}
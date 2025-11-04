package com.example.flowerproject.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.flowerproject.databinding.FragmentFlowerListBinding;
import com.example.flowerproject.databinding.ListItemFlowerBinding;
import com.example.flowerproject.models.Flower;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FlowerListFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FlowerListFragment extends Fragment {

    FragmentFlowerListBinding binding;
    ArrayList<Flower> flowerList = new ArrayList<>();

    RecyclerView recyclerView;
    FlowerAdapter flowerAdapter;

    public FlowerListFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static FlowerListFragment newInstance() {
        FlowerListFragment fragment = new FlowerListFragment();
        Bundle args = new Bundle();

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentFlowerListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        flowerList = mListener.getFlowerList();

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));

        flowerAdapter = new FlowerAdapter();
        recyclerView.setAdapter(flowerAdapter);
        flowerAdapter.notifyDataSetChanged();

        binding.button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goBackToHome();
            }
        });
    }

    FlowerListListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (FlowerListListener) context;
    }

    public interface FlowerListListener {
        ArrayList getFlowerList();

        void goToFlowerDetails(Flower flower);

        void goBackToHome();

    }

    class FlowerAdapter extends RecyclerView.Adapter<FlowerAdapter.FlowerListViewHolder> {

        @NonNull
        @Override
        public FlowerListViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemFlowerBinding binding = ListItemFlowerBinding.inflate(getLayoutInflater(), parent, false);
            return new FlowerListViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull FlowerListViewHolder holder, int position) {
            Flower flower;
            flower = flowerList.get(position);
            holder.SetupUI(flower);
        }

        @Override
        public int getItemCount() {
            return flowerList.size();
        }

        class FlowerListViewHolder extends RecyclerView.ViewHolder {
            ListItemFlowerBinding mBinding;

            public FlowerListViewHolder(ListItemFlowerBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void SetupUI(Flower flower) {
                mBinding.imageViewFlower.setImageResource(flower.getImageResourceId());
                mBinding.textViewFlowerName.setText(flower.getName());
                mBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.goToFlowerDetails(flower);
                    }
                });
            }
        }


    }
}
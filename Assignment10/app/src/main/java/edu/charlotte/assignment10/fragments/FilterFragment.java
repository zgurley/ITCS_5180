package edu.charlotte.assignment10.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

import edu.charlotte.assignment10.R;
import edu.charlotte.assignment10.databinding.FragmentFilterBinding;
import edu.charlotte.assignment10.databinding.ListItemImageFilterBinding;
import edu.charlotte.assignment10.databinding.ListItemTextFilterBinding;
import edu.charlotte.assignment10.models.User;

public class FilterFragment extends Fragment {
    public FilterFragment() {
        // Required empty public constructor
    }

    RecyclerView nameRecyclerView;
    RecyclerView ageRecyclerView;
    RecyclerView feelingRecyclerView;

    NameAdapter nameAdapter;
    AgeAdapter ageAdapter;
    FeelingAdapter feelingAdapter;

    ArrayList<String> nameLetterList = new ArrayList<>();
    ArrayList<String> ageList = new ArrayList<>();
    ArrayList<Integer> feelingList = new ArrayList<>();

    ArrayList<User> userList = new ArrayList<>();

    FragmentFilterBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentFilterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        userList = mListener.getAllUsersFilter();

        for (User user: userList) {
            if (!nameLetterList.contains(user.getName().substring(0, 1).toUpperCase())) {
                nameLetterList.add(user.getName().substring(0, 1).toUpperCase());
            }
            if (!ageList.contains(user.getAgeGroup())) {
                ageList.add(user.getAgeGroup());
            }

            if (!feelingList.contains(user.getMood().getImageResourceId())) {
                feelingList.add(user.getMood().getImageResourceId());
            }

        }

        nameRecyclerView = binding.recyclerViewName;
        nameRecyclerView.setHasFixedSize(true);
        ageRecyclerView = binding.recyclerViewAge;
        ageRecyclerView.setHasFixedSize(true);
        feelingRecyclerView = binding.recyclerViewFeeling;
        feelingRecyclerView.setHasFixedSize(true);

        nameRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        ageRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        feelingRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));

        nameAdapter = new NameAdapter();
        ageAdapter = new AgeAdapter();
        feelingAdapter = new FeelingAdapter();

        nameRecyclerView.setAdapter(nameAdapter);
        ageRecyclerView.setAdapter(ageAdapter);
        feelingRecyclerView.setAdapter(feelingAdapter);

        binding.buttonClearFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.onFilterSelected("null", "null");
            }
        });

    }

    FilterListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (FilterListener) context;
    }

    public interface FilterListener {
        void onFilterSelected(String category, String criteria);
        void onFilterSelected(String category, Integer criteria);
        void onFilterCancel();

        ArrayList<User> getAllUsersFilter();
    }

    class NameAdapter extends RecyclerView.Adapter<NameAdapter.NameViewHolder> {

        @NonNull
        @Override
        public NameViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemTextFilterBinding binding = ListItemTextFilterBinding.inflate(getLayoutInflater(), parent, false);
            return new NameViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull NameViewHolder holder, int position) {
            String nameLetter = nameLetterList.get(position);
            holder.setupUI(nameLetter);
        }

        @Override
        public int getItemCount() {
            return nameLetterList.size();
        }

        class NameViewHolder extends RecyclerView.ViewHolder {

            ListItemTextFilterBinding mBinding;

            public NameViewHolder(ListItemTextFilterBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void setupUI(String nameLetter) {
                mBinding.textView.setText(nameLetter);

                mBinding.textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.onFilterSelected("Name", nameLetter);
                    }
                });
            }
        }
    }

    class AgeAdapter extends RecyclerView.Adapter<AgeAdapter.AgeViewHolder> {

        @NonNull
        @Override
        public AgeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemTextFilterBinding binding = ListItemTextFilterBinding.inflate(getLayoutInflater(), parent, false);
            return new AgeViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull AgeViewHolder holder, int position) {
            String age = ageList.get(position);
            holder.setupUI(age);
        }

        @Override
        public int getItemCount() {
            return ageList.size();
        }

        class AgeViewHolder extends RecyclerView.ViewHolder {

            ListItemTextFilterBinding mBinding;

            public AgeViewHolder(ListItemTextFilterBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void setupUI(String age) {
                mBinding.textView.setText(age);

                mBinding.textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.onFilterSelected("Age", age);
                    }
                });
            }
        }
    }

    class FeelingAdapter extends RecyclerView.Adapter<FeelingAdapter.FeelingViewHolder> {

        @NonNull
        @Override
        public FeelingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemImageFilterBinding binding = ListItemImageFilterBinding.inflate(getLayoutInflater(), parent, false);
            return new FeelingViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull FeelingViewHolder holder, int position) {
            Integer imageID = feelingList.get(position);
            holder.setupUI(imageID);
        }

        @Override
        public int getItemCount() {
            return feelingList.size();
        }

        class FeelingViewHolder extends RecyclerView.ViewHolder {

            ListItemImageFilterBinding mBinding;

            public FeelingViewHolder(ListItemImageFilterBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void setupUI(Integer imageID) {
                mBinding.imageView.setImageResource(imageID);

                mBinding.imageView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.onFilterSelected("Feeling", imageID);
                    }
                });
            }
        }
    }
}
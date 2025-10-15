package com.example.assignment8.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.assignment8.R;
import com.example.assignment8.databinding.FragmentSelectPriorityBinding;
import com.example.assignment8.databinding.TaskListItemBinding;
import com.example.assignment8.models.Task;

import com.example.assignment8.databinding.SelectionListItemBinding;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link SelectPriorityFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class SelectPriorityFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    ArrayList<String> mPriorities = new ArrayList<>();
    RecyclerView recyclerView;
    FragmentSelectPriorityBinding binding;
    PriorityAdapter priorityAdapter;

    public SelectPriorityFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment SelectPriorityFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static SelectPriorityFragment newInstance(String param1, String param2) {
        SelectPriorityFragment fragment = new SelectPriorityFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }

        mPriorities.add("Very Low");
        mPriorities.add("Low");
        mPriorities.add("Medium");
        mPriorities.add("High");
        mPriorities.add("Very High");
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSelectPriorityBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        priorityAdapter = new SelectPriorityFragment.PriorityAdapter();
        recyclerView.setAdapter(priorityAdapter);


        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.cancelPriority();
            }
        });
    }


    PriorityFragmentListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (PriorityFragmentListener) context;
    }

    public interface PriorityFragmentListener {
        void submitPriority(String priorityStr, int priority);
        void cancelPriority();
    }

    class PriorityAdapter extends RecyclerView.Adapter<PriorityAdapter.PriorityViewHolder> {


        @NonNull
        @Override
        public PriorityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            SelectionListItemBinding binding = SelectionListItemBinding.inflate(getLayoutInflater(), parent,false);
            return new PriorityViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull PriorityViewHolder holder, int position) {
            String priority = mPriorities.get(position);
            holder.setupUI(priority);
        }

        @Override
        public int getItemCount() {
            return mPriorities.size();
        }

        class PriorityViewHolder extends RecyclerView.ViewHolder {
            SelectionListItemBinding mBinding;
            public PriorityViewHolder(SelectionListItemBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }


            public void setupUI(String prioritystr) {
                mBinding.textView.setText(prioritystr);

                mBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        int priority = mPriorities.indexOf(prioritystr);

                        mListener.submitPriority(prioritystr, priority);

                        Log.d("TEST", "Prioritystr: " + prioritystr + " PriorityIndex: " + priority);

                    }
                });
            }
        }
    }
}
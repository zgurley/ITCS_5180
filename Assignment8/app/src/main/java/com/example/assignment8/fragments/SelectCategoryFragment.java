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
import com.example.assignment8.databinding.FragmentSelectCategoryBinding;
import com.example.assignment8.databinding.FragmentSelectPriorityBinding;
import com.example.assignment8.databinding.SelectionListItemBinding;
import com.example.assignment8.models.Data;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link SelectCategoryFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class SelectCategoryFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    ArrayList<String> mCategories = new ArrayList<String>();
    RecyclerView recyclerView;
    CategoryAdapter categoryAdapter;

    FragmentSelectCategoryBinding binding;

    public SelectCategoryFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment SelectCategoryFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static SelectCategoryFragment newInstance(String param1, String param2) {
        SelectCategoryFragment fragment = new SelectCategoryFragment();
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

        for (String category: Data.categories) {
            mCategories.add(category);
        }
        Log.d("Category", "onCreate: " + mCategories);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentSelectCategoryBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.cancelCategory();
            }
        });

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        categoryAdapter = new SelectCategoryFragment.CategoryAdapter();
        recyclerView.setAdapter(categoryAdapter);


    }

    SelectCategoryFragmentListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (SelectCategoryFragmentListener) context;
    }

    public interface SelectCategoryFragmentListener {
        void submitCategory(String category);
        void cancelCategory();
    }

    class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

        @NonNull
        @Override
        public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            SelectionListItemBinding binding = SelectionListItemBinding.inflate(getLayoutInflater(), parent, false);
            return new CategoryViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
            String category = mCategories.get(position);
            holder.setupUI(category);
        }

        @Override
        public int getItemCount() {
            return mCategories.size();
        }

        class CategoryViewHolder extends RecyclerView.ViewHolder {
            SelectionListItemBinding mBinding;
            public CategoryViewHolder(SelectionListItemBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void setupUI(String category) {
                mBinding.textView.setText(category);
                mBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.submitCategory(category);
                        Log.d("TEST", "category: " + category);
                    }
                });
            }
        }
    }
}
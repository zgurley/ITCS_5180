package edu.charlotte.evaluation02.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.text.SimpleDateFormat;
import java.util.Date;

import edu.charlotte.evaluation02.R;
import edu.charlotte.evaluation02.databinding.FragmentCreateTaskBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CreateTaskFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CreateTaskFragment extends Fragment {

    String mPriority;
    String mCategory;
    Date mStartDate;
    Date mEndDate;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public CreateTaskFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment CreateTaskFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static CreateTaskFragment newInstance(String param1, String param2) {
        CreateTaskFragment fragment = new CreateTaskFragment();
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
    }

    FragmentCreateTaskBinding binding;
    String selectedPriority, selectedCategory;
    Date selectedStartDate, selectedEndDate;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCreateTaskBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Date currentDate = new Date();
        String pattern = "MM/dd/yyyy";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);

        if (mPriority != null) {
            binding.textViewPriority.setText(mPriority);
        } else {binding.textViewPriority.setText("N/A");}

        if (mCategory != null) {
            binding.textViewCategory.setText(mCategory);
        } else {binding.textViewCategory.setText("N/A");}


        if (mStartDate != null) {
            String formattedStartDate = simpleDateFormat.format(mStartDate);
            binding.textViewStartDate.setText(formattedStartDate);
        } else {binding.textViewStartDate.setText("N/A");}

        if (mEndDate != null) {
            String formattedEndDate = simpleDateFormat.format(mEndDate);
            binding.textViewEndDate.setText(formattedEndDate);
        } else {binding.textViewEndDate.setText("N/A");}


        binding.buttonCreateTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        binding.buttonSelectPriority.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goToPriority();
            }
        });

        binding.buttonSelectCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goToCategory();
            }
        });


        binding.buttonSelectStartDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goToStartDate();
            }
        });

        binding.buttonSelectEndDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goToEndDate();
            }
        });

        binding.buttonCreateTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mPriority != null && mCategory != null
                        && mStartDate != null
                        && mEndDate != null) {

                }
            }
        });

    }

    CreateTaskListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (CreateTaskListener) context;
    }

    public void setPriority(String priority) {
        mPriority = priority;
    }
    public void setCategory(String category) {
        mCategory = category;
    }
    public void setStartDate(Date startDate) {
        mStartDate = startDate;
    }
    public void setEndDate(Date endDate) {
        mEndDate = endDate;
    }

    public interface CreateTaskListener {
        void goToPriority();
        void goToCategory();
        void goToStartDate();
        void goToEndDate();


    }
}
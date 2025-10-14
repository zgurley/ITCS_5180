package com.example.assignment9gurley;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.assignment9gurley.databinding.FragmentStatsBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link StatsFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class StatsFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM_QUESTIONNUM = "ARG_PARAM_QUESTIONNUM";
    private static final String ARG_PARAM_CORRECTNUM = "ARG_PARAM_CORRECTNUM";

    // TODO: Rename and change types of parameters
    private int mQuestionNum;
    private int mCorrectNum;

    FragmentStatsBinding binding;

    public StatsFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment StatsFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static StatsFragment newInstance(int param1, int param2) {
        StatsFragment fragment = new StatsFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_PARAM_QUESTIONNUM, param1);
        args.putInt(ARG_PARAM_CORRECTNUM, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mQuestionNum = getArguments().getInt(ARG_PARAM_QUESTIONNUM);
            mCorrectNum = getArguments().getInt(ARG_PARAM_CORRECTNUM);
        }
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.textViewWinNote.setText("You answered " + mCorrectNum + " out of " + mQuestionNum + " questions correctly");

        binding.buttonRestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.restartGame();
            }
        });
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentStatsBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    StatListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (StatListener) context;
    }

    public interface StatListener {
        void restartGame();
    }
}
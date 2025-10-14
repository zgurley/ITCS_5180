package com.example.assignment9gurley;

import static android.widget.Toast.LENGTH_SHORT;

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
import android.widget.Toast;

import com.example.assignment9gurley.databinding.FragmentTriviaBinding;
import com.example.assignment9gurley.models.Question;
import com.example.assignment9gurley.models.Trivia;

import java.util.ArrayList;
import com.squareup.picasso.Picasso;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link TriviaFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class TriviaFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM_TRIVIALIST = "ARG_PARAM_TRIVIALIST";

    // TODO: Rename and change types of parameters
    private Trivia mTrivia;
    ListView listView;
    private ArrayList<Question> mQuestions = new ArrayList<>();
    private Question mQuestion;
    private int questionIndex;
    private int answerIndex;
    private int correctAnswerNum = 0;

    ArrayAdapter<String> adapter;
    FragmentTriviaBinding binding;

    public TriviaFragment() {
        // Required empty public constructor
    }
    public static TriviaFragment newInstance(Trivia Trivia) {
        TriviaFragment fragment = new TriviaFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM_TRIVIALIST, Trivia);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mTrivia = (Trivia) getArguments().getSerializable(ARG_PARAM_TRIVIALIST);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentTriviaBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        questionIndex = 0;
        mQuestions = mTrivia.getQuestions();
        listView = binding.listView;
        setupUI();

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (position == answerIndex) {
                    correctAnswerNum++;
                } else {
                    Toast.makeText(getContext(), "Incorrect", LENGTH_SHORT).show();
                }

                questionIndex++;

                if (questionIndex < mQuestions.size()) {
                    setupUI();
                } else {
                    mListener.goToStat(mQuestions.size(), correctAnswerNum);
                }
            }
        });


        binding.buttonClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.closeTrivia();
            }
        });

    }

    public void setupUI() {
        mQuestion = mQuestions.get(questionIndex);
        answerIndex = mQuestion.getCorrectAnswerIndex();

        String imageUrl = mQuestion.getImgUrl();
        if (imageUrl == null) {
            binding.imageView.setImageResource(R.drawable.blankprofile);

        } else {
            Picasso.get()
                    .load(imageUrl)
                    .into(binding.imageView); // The ImageView to load the image into
        }




        binding.textViewQuestionNumber.setText("Question " + (questionIndex + 1) + " of " + mQuestions.size());
        binding.textViewQuestion.setText(mQuestion.getQuestion());
        adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, android.R.id.text1, mQuestion.getAnswers());
        listView.setAdapter(adapter);

    }

    TriviaListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (TriviaListener) context;
    }

    public interface TriviaListener {
        void closeTrivia();
        void goToStat(int questionNum, int correctNum);
    }
}
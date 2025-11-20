package edu.charlotte.assignment14.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Objects;

import edu.charlotte.assignment14.R;
import edu.charlotte.assignment14.databinding.FragmentAddTaskBinding;
import edu.charlotte.assignment14.models.Priority;
import edu.charlotte.assignment14.models.Task;

public class AddTaskFragment extends Fragment {
    private Priority selectedPriority;
    private String selectedCategory;
    FirebaseFirestore db;
    FirebaseAuth mAuth;

    public void setSelectedPriority(Priority selectedPriority) {
        this.selectedPriority = selectedPriority;
    }

    public void setSelectedCategory(String selectedCategory) {
        this.selectedCategory = selectedCategory;
    }

    public AddTaskFragment() {
        // Required empty public constructor
    }

    FragmentAddTaskBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAddTaskBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        binding.buttonSelectCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoSelectCategory();
            }
        });

        binding.buttonSelectPriority.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoSelectPriority();
            }
        });

        binding.buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = binding.editTextName.getText().toString();
                if(name.isEmpty() || selectedCategory == null || selectedPriority == null) {
                    Toast.makeText(getActivity(), "Enter Name !!", Toast.LENGTH_SHORT).show();
                } else if(selectedCategory == null) {
                    Toast.makeText(getActivity(), "Select Category !!", Toast.LENGTH_SHORT).show();
                } else if(selectedPriority == null) {
                    Toast.makeText(getActivity(), "Select Priority !!", Toast.LENGTH_SHORT).show();
                } else {
                    //Task task = new Task(name, selectedCategory, selectedPriority);
                    //mListener.onTaskAdded(task);

                    HashMap<String, String> tasks = new HashMap<>();
                    tasks.put("name", name);
                    tasks.put("category", selectedCategory);
                    tasks.put("priority", selectedPriority.toString());

                    Task mTask = new Task(name, selectedCategory, selectedPriority);

                    db.collection(mAuth.getUid()).add(tasks).addOnCompleteListener(new OnCompleteListener<DocumentReference>() {
                        @Override
                        public void onComplete(@NonNull com.google.android.gms.tasks.Task<DocumentReference> task) {
                            if (task.isSuccessful()) {
                                mListener.onTaskAdded(mTask);
                            } else {
                                Toast.makeText(getContext(), task.getException().toString(), Toast.LENGTH_SHORT).show();
                            }
                        }
                    });

                }
            }
        });

        if(selectedCategory != null) {
            binding.textViewCategory.setText(selectedCategory);
        } else {
            binding.textViewCategory.setText("N/A");
        }

        if(selectedPriority != null) {
            binding.textViewPriority.setText(selectedPriority.getName());
        } else {
            binding.textViewPriority.setText("N/A");
        }
    }

    AddTaskListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof AddTaskListener) {
            mListener = (AddTaskListener) context;
        } else {
            throw new RuntimeException(context.toString() + " must implement AddTaskListener");
        }
    }

    public interface AddTaskListener {
        void gotoSelectPriority();
        void gotoSelectCategory();
        void onTaskAdded(Task task);
        void onCancelSelection();
    }
}
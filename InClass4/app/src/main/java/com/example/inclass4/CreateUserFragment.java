package com.example.inclass4;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.renderscript.ScriptGroup;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.Toast;

import com.example.inclass4.databinding.FragmentCreateUserBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CreateUserFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CreateUserFragment extends Fragment {



    public CreateUserFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }

    FragmentCreateUserBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentCreateUserBinding.inflate(inflater, container, false);
        return binding.getRoot();
        //return inflater.inflate(R.layout.fragment_create_user, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.buttonNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = binding.editTextTextName.getText().toString();
                String email = binding.editTextTextEmail.getText().toString();
                String role = "";
                int radioOption = binding.radioGroup.getCheckedRadioButtonId();
                if (radioOption != -1) {
                    RadioButton selectedButton = binding.radioGroup.findViewById(radioOption);
                    role = selectedButton.getText().toString();
                } else {
                    Toast.makeText(getActivity(), "Please select your role", Toast.LENGTH_SHORT).show();
                }

                if(name.isBlank()) {
                    Toast.makeText(getActivity(), "Please enter your Name", Toast.LENGTH_SHORT).show();

                }

                if (email.isBlank()) {
                    Toast.makeText(getActivity(), "Please enter your Email", Toast.LENGTH_SHORT).show();
                }

                if (!name.isBlank() && !email.isBlank() && !role.isBlank()) {
                    User user = new User(name, email, role);
                    mListener.setUser(user);
                }





            }
        });
    }

    CreateUserListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (CreateUserListener) context;
    }

    public interface CreateUserListener {
        //void goToProfile(User user);
        void setUser(User user);
    }
}
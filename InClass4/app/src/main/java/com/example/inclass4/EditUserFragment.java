package com.example.inclass4;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import com.example.inclass4.databinding.FragmentEditUserBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link EditUserFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class EditUserFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM_USER = "user";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    private User mUser;

    public EditUserFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment EditUserFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static EditUserFragment newInstance(User param1) {
        EditUserFragment fragment = new EditUserFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM_USER, param1);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mUser = (User) getArguments().getSerializable(ARG_PARAM_USER);
        }
    }

    FragmentEditUserBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentEditUserBinding.inflate(inflater, container, false);
        return binding.getRoot();
        //return inflater.inflate(R.layout.fragment_edit_user, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.editUserTextName.setText(mUser.getName());
        binding.editUserTextEmail.setText(mUser.getEmail());


        String role = mUser.getRole();
        RadioGroup roleGroup = binding.radioGroupEditUser;

        // Loop through the RadioGroup's children to find the matching role
        for (int i = 0; i < roleGroup.getChildCount(); i++) {
            if (roleGroup.getChildAt(i) instanceof RadioButton) {
                RadioButton radioButton = (RadioButton) roleGroup.getChildAt(i);
                if (radioButton.getText().toString().equals(role)) {
                    radioButton.setChecked(true);
                    break;
                }
            }
        }

        binding.buttonCancelUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.cancelEdit();
            }
        });

        binding.buttonSubmitEditUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = binding.editUserTextName.getText().toString();
                String email = binding.editUserTextEmail.getText().toString();
                String role = "";
                int radioOption = binding.radioGroupEditUser.getCheckedRadioButtonId();
                if (radioOption != -1) {
                    RadioButton selectedButton = binding.radioGroupEditUser.findViewById(radioOption);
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
                    mListener.submitEdit(user);
                }
            }
        });



    }

    EditUserListener mListener;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (EditUserListener) context;
    }

    public interface EditUserListener {
        void cancelEdit();
        void submitEdit(User user);
    }
}
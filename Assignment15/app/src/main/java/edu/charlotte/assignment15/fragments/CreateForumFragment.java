package edu.charlotte.assignment15.fragments;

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
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import org.checkerframework.checker.units.qual.A;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import edu.charlotte.assignment15.databinding.FragmentCreateForumBinding;

public class CreateForumFragment extends Fragment {

    public CreateForumFragment() {
        // Required empty public constructor
    }

    FragmentCreateForumBinding binding;
    FirebaseFirestore db;
    FirebaseAuth mAuth;
    String name;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCreateForumBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();


        binding.buttonCancelAddForum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.cancel();
            }
        });


        binding.buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = binding.editTextTitle.getText().toString();
                String description = binding.editTextTextDescription.getText().toString();
                if(title.isEmpty()){
                    Toast.makeText(getActivity(), "Enter valid title!", Toast.LENGTH_SHORT).show();
                } else if (description.isEmpty()){
                    Toast.makeText(getActivity(), "Enter valid description!", Toast.LENGTH_SHORT).show();
                } else {
                    HashMap<String, Object> forum = new HashMap<>();

                    forum.put("title", title);
                    forum.put("description", description);
                    forum.put("creatorID", mAuth.getUid());

                    forum.put("likedUsers", new ArrayList<>());


                    SimpleDateFormat formatter = new SimpleDateFormat("MM-dd-yyyy hh:mm a");
                    Date date = new Date();
                    forum.put("date", formatter.format(date));
                    forum.put("creatorName", name);

                    db.collection("Forums").add(forum).addOnCompleteListener(new OnCompleteListener<DocumentReference>() {
                        @Override
                        public void onComplete(@NonNull Task<DocumentReference> task) {
                            if (task.isSuccessful()) {
                                mListener.sumbit();
                            }
                        }
                    });
                }
            }
        });


        db.collection("Users").document(mAuth.getUid()).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful()) {
                    Map<String, Object> data = task.getResult().getData();

                    if (data != null && data.containsKey("name")) {
                        name = data.get("name").toString();
                    } else {
                        Toast.makeText(getActivity(), "Username missing!", Toast.LENGTH_SHORT).show();
                    }

                } else {

                }
            }
        });
    }


    CreateListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (CreateListener) context;
    }

    public interface CreateListener {
        void sumbit();
        void cancel();
    }
}
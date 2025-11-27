package edu.charlotte.assignment15.fragments;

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

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Map;

import edu.charlotte.assignment15.Forum;
import edu.charlotte.assignment15.R;
import edu.charlotte.assignment15.databinding.ForumRowItemBinding;
import edu.charlotte.assignment15.databinding.FragmentForumsBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ForumsFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ForumsFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public ForumsFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment ForumFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static ForumsFragment newInstance(String param1, String param2) {
        ForumsFragment fragment = new ForumsFragment();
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

    FragmentForumsBinding binding;

    ForumsAdapter adapter;
    RecyclerView recyclerView;

    FirebaseFirestore db;
    FirebaseAuth mAuth;
    ListenerRegistration registration;

    ArrayList<Forum> mForums = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentForumsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.buttonLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {mListener.logout();}
        });

        binding.buttonCreateForum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.addForum();
            }
        });

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new ForumsAdapter();
        recyclerView.setAdapter(adapter);

        registration = db.collection(mAuth.getUid()).addSnapshotListener(new EventListener<QuerySnapshot>() {
            @Override
            public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                if (error != null) {
                    Log.w("demo", "listen:error", error);
                    return;
                }

                getData();
            }
        });

    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        registration.remove();
    }

    private void getData() {

        mForums.clear();
        db.collection("Forums").get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull com.google.android.gms.tasks.Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document: task.getResult()) {
                                Map<String, Object> data = document.getData();

                                String title = data.get("title").toString();
                                String creatorID = data.get("creatorID").toString();
                                String creatorName = data.get("creatorName").toString();
                                String description = data.get("description").toString();
                                String date = data.get("date").toString();
                                String formID = document.getId();
                                ArrayList<String> likedUsers = (ArrayList<String>) data.get("likedUsers");

                                Forum forum = new Forum(title, creatorID, creatorName, description, date, likedUsers, formID);
                                mForums.add(forum);

                            }

                            adapter.notifyDataSetChanged();
                        }
                    }
                });
    }


    class ForumsAdapter extends RecyclerView.Adapter<ForumsAdapter.ForumViewHolder> {


        @NonNull
        @Override
        public ForumViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ForumRowItemBinding itemBinding = ForumRowItemBinding.inflate(getLayoutInflater(), parent, false);
            return new ForumViewHolder(itemBinding);
        }

        @Override
        public void onBindViewHolder(@NonNull ForumViewHolder holder, int position) {
            Forum forum = mForums.get(position);
            holder.bind(forum);
        }

        @Override
        public int getItemCount() {
            return mForums.size();
        }

        class ForumViewHolder extends RecyclerView.ViewHolder {
            ForumRowItemBinding itemBinding;
            public ForumViewHolder(ForumRowItemBinding itemBinding) {
                super(itemBinding.getRoot());
                this.itemBinding = itemBinding;
            }

            public void bind(Forum forum) {
                // TODO setup list item UI
                itemBinding.textViewForumCreatedBy.setText(forum.getCreatorName());
                itemBinding.textViewForumTitle.setText(forum.getTitle());
                itemBinding.textViewForumText.setText(forum.getDescription());

                int numLikes;
                if (forum.getLikedUsers() != null) {
                    numLikes = forum.getLikedUsers().size();
                } else {
                    numLikes = 0;
                }


                String date = forum.getDate();


                itemBinding.textViewForumLikesDate.setText(numLikes + " Likes | " + date);


                itemBinding.imageViewLike.setImageResource(R.drawable.like_not_favorite);

                itemBinding.imageViewDelete.setVisibility(View.GONE);

                if (forum.getCreatorID().equals(mAuth.getUid())) {
                    itemBinding.imageViewDelete.setVisibility(View.VISIBLE);
                    itemBinding.imageViewDelete.setImageResource(R.drawable.rubbish_bin);

                    itemBinding.imageViewDelete.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            db.collection("Forums").document(forum.getFormID()).delete();
                            getData();
                        }
                    });
                }


                if (forum.getLikedUsers().contains(mAuth.getUid())) {
                    itemBinding.imageViewLike.setImageResource(R.drawable.like_favorite);
                } else {
                    itemBinding.imageViewLike.setImageResource(R.drawable.like_not_favorite);
                }


                itemBinding.imageViewLike.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        DocumentReference docRef = db.collection("Forums")
                                .document(forum.getFormID());

                        if (forum.getLikedUsers().contains(mAuth.getUid())) {
                            docRef.update("likedUsers", FieldValue.arrayRemove(mAuth.getUid()));

                        } else {
                            docRef.update("likedUsers", FieldValue.arrayUnion(mAuth.getUid()));
                        }

                        getData();
                    }
                });




                itemBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.goToForum(forum.getFormID());
                    }
                });

            }
        }
    }


    ForumsListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (ForumsListener) context;
    }

    public interface ForumsListener {
        void logout();
        void goToForum(String formID);
        void addForum();
    }

}
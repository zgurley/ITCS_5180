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
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import org.checkerframework.checker.units.qual.C;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import edu.charlotte.assignment15.Comment;
import edu.charlotte.assignment15.Forum;
import edu.charlotte.assignment15.R;
import edu.charlotte.assignment15.databinding.CommentRowItemBinding;
import edu.charlotte.assignment15.databinding.FragmentForumBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ForumFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ForumFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM_FORUMID = "ARG_PARAM_FORUMID";

    // TODO: Rename and change types of parameters
    private String mForumID;

    public ForumFragment() {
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
    public static ForumFragment newInstance(String param1) {
        ForumFragment fragment = new ForumFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM_FORUMID, param1);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mForumID = getArguments().getString(ARG_PARAM_FORUMID);
        }
    }

    FragmentForumBinding binding;
    FirebaseFirestore db;
    FirebaseAuth mAuth;
    ListenerRegistration registration;
    RecyclerView recyclerView;
    ForumAdapter adapter;

    ArrayList<Comment> comments = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentForumBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();


        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new ForumAdapter();
        recyclerView.setAdapter(adapter);


        registration = db.collection("Forums").document(mForumID).collection("Comments").addSnapshotListener(new EventListener<QuerySnapshot>() {
            @Override
            public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                if (error != null) {
                    Log.w("demo", "listen:error", error);
                    return;
                }

                getData();
            }
        });

        binding.buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goToForums();
            }
        });


        binding.buttonSubmitComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String comment = binding.editTextComment.getText().toString();


                binding.editTextComment.setText("");

                if (comment.isEmpty()) {
                    Toast.makeText(getActivity(), "Please enter a valid comment", Toast.LENGTH_SHORT).show();
                } else {
                    HashMap<String, Object> data = new HashMap<>();

                    data.put("comment", comment);
                    data.put("userID", mAuth.getUid());


                    //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

                    SimpleDateFormat formatter = new SimpleDateFormat("MM-dd-yyyy hh:mm a");


                    Date date = new Date();
                    data.put("date", formatter.format(date));


                    db.collection("Users").document(mAuth.getUid()).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                        @Override
                        public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                            data.put("userName",task.getResult().getData().get("name").toString());

                            db.collection("Forums").document(mForumID).collection("Comments")
                                    .document().set(data)
                                    .addOnCompleteListener(new OnCompleteListener<Void>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Void> task) {
                                            getData();
                                        }
                                    });
                        }
                    });



                }
            }
        });
    }

    void getData() {
        DocumentReference docRef = db.collection("Forums").document(mForumID);

        comments.clear();
        docRef.get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (!task.isSuccessful()){return;}


                Map<String, Object> data = task.getResult().getData();

                binding.textViewForumTitle.setText(data.get("title").toString());
                binding.textViewForumText.setText(data.get("description").toString());
                binding.textViewForumCreatedBy.setText(data.get("creatorName").toString());


                docRef.collection("Comments").get().addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> mTask) {
                        for (QueryDocumentSnapshot document: mTask.getResult()) {
                            Map<String, Object> mData = document.getData();

                            String userID = mData.get("userID").toString();
                            String mComment = mData.get("comment").toString();
                            String date = mData.get("date").toString();
                            String userName = mData.get("userName").toString();



                            comments.add(new Comment(userID, userName, mComment, date, document.getId()));


                        }

                        binding.textViewCommentsCount.setText(comments.size() + " Comments");

                        adapter.notifyDataSetChanged();
                    }
                });


            }
        });
    }


    ForumListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (ForumListener) context;
    }

    public interface ForumListener {
        void goToForums();
    }

    class ForumAdapter extends RecyclerView.Adapter<ForumAdapter.ForumViewHolder> {


        @NonNull
        @Override
        public ForumViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            CommentRowItemBinding itemBinding = CommentRowItemBinding.inflate(getLayoutInflater(), parent, false);
            return new ForumViewHolder(itemBinding);
        }

        @Override
        public void onBindViewHolder(@NonNull ForumViewHolder holder, int position) {
            Comment comment = comments.get(position);
            holder.bind(comment);
        }

        @Override
        public int getItemCount() {
            return comments.size();
        }

        class ForumViewHolder extends RecyclerView.ViewHolder {
            CommentRowItemBinding itemBinding;
            public ForumViewHolder(CommentRowItemBinding itemBinding) {
                super(itemBinding.getRoot());
                this.itemBinding = itemBinding;
            }

            public void bind(Comment comment) {
                // TODO setup list item UI

                String date = comment.getDate();

                itemBinding.textViewCommentCreatedAt.setText(date);
                itemBinding.textViewCommentCreatedBy.setText(comment.getUserName());
                itemBinding.textViewCommentText.setText(comment.getComment());

                Log.d("demo", comment.toString());



                itemBinding.imageViewDelete.setVisibility(View.GONE);

                if (comment.getUserID().equals(mAuth.getUid())) {
                    itemBinding.imageViewDelete.setVisibility(View.VISIBLE);
                    itemBinding.imageViewDelete.setImageResource(R.drawable.rubbish_bin);

                    itemBinding.imageViewDelete.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            db.collection("Forums").document(mForumID).collection("Comments").document(comment.getCommentID()).delete();
                        }
                    });
                }

            }
        }
    }


}
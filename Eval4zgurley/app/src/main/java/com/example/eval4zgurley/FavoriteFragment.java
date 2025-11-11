package com.example.eval4zgurley;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.eval4zgurley.databinding.FragmentFavoriteBinding;
import com.example.eval4zgurley.databinding.ListItemPlaylistBinding;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FavoriteFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FavoriteFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    AppDatabase db;
    FavoriteAdapter adapter;
    RecyclerView recyclerView;

    FragmentFavoriteBinding binding;

    List<PlaylistEntry> mEntries;

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public FavoriteFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment FavoriteFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static FavoriteFragment newInstance(String param1, String param2) {
        FavoriteFragment fragment = new FavoriteFragment();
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

        db = Room.databaseBuilder(getContext(), AppDatabase.class, "playlist.db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentFavoriteBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mEntries = db.entryDao().getAll();

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new FavoriteAdapter();
        recyclerView.setAdapter(adapter);

        binding.buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goBack();
            }
        });


    }

    FavoriteListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (FavoriteListener) context;
    }

    public interface FavoriteListener {
        void goBack();
    }

    class FavoriteAdapter extends RecyclerView.Adapter<FavoriteAdapter.FavoriteViewHolder> {

        @NonNull
        @Override
        public FavoriteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemPlaylistBinding binding = ListItemPlaylistBinding.inflate(getLayoutInflater(), parent, false);
            return new FavoriteViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull FavoriteViewHolder holder, int position) {
            PlaylistEntry playlist = mEntries.get(position);
            holder.setupUI(playlist);
        }

        @Override
        public int getItemCount() {
            return mEntries.size();
        }



        class FavoriteViewHolder extends RecyclerView.ViewHolder {
            ListItemPlaylistBinding mBinding;
            public FavoriteViewHolder(ListItemPlaylistBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void setupUI(PlaylistEntry playlist) {
                mBinding.textViewArtistName.setText(playlist.getArtistName());
                mBinding.textViewCollectionName.setText(playlist.getCollectionName());
                mBinding.textViewGenre.setText(playlist.getGenreList().toString());
                mBinding.textViewReleaseDate.setText(playlist.getReleaseDate());
                mBinding.imageViewFavorite.setImageResource(R.drawable.ic_remove);

                Picasso.get().load(playlist.getArtworkUrl()).into(mBinding.imageViewAlbumCover);

                mBinding.imageViewFavorite.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        db.entryDao().delete(playlist);
                        mEntries = db.entryDao().getAll();
                        adapter.notifyDataSetChanged();
                    }
                });
            }
        }
    }
}
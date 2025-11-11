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

import com.example.eval4zgurley.databinding.FragmentPlaylistBinding;
import com.example.eval4zgurley.databinding.ListItemPlaylistBinding;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link PlaylistFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class PlaylistFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    private final OkHttpClient client = new OkHttpClient();
    ArrayList<Playlist> mPlaylist = new ArrayList<>();

    FragmentPlaylistBinding binding;
    PlaylistAdapter adapter;

    RecyclerView recyclerView;
    AppDatabase db;

    public PlaylistFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment PlaylistFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static PlaylistFragment newInstance(String param1, String param2) {
        PlaylistFragment fragment = new PlaylistFragment();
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

        Request request = new Request.Builder()
                .url("https://www.theappsdr.com/design.json")
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {

            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (response.isSuccessful()) {
                    //Log.d("TAG", "onResponse: " + response.body().string());
                    try {
                        JSONObject jsonObject = new JSONObject(response.body().string());
                        JSONArray list = jsonObject.getJSONArray("results");

                        for (int i=0; i < list.length(); i++) {
                            JSONObject playlistObj = list.getJSONObject(i);
                            mPlaylist.add(new Playlist(playlistObj));
                        }



                        requireActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                adapter.notifyDataSetChanged();
                            }
                        });


                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }

                }
            }
        });
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentPlaylistBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new PlaylistAdapter();
        recyclerView.setAdapter(adapter);

        binding.buttonFavorites.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goToFavorites();
            }
        });

    }

    PlaylistListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (PlaylistListener) context;
    }

    public interface PlaylistListener {
        void goToFavorites();
    }

    class PlaylistAdapter extends RecyclerView.Adapter<PlaylistAdapter.PlaylistViewHolder> {

        @NonNull
        @Override
        public PlaylistViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemPlaylistBinding binding = ListItemPlaylistBinding.inflate(getLayoutInflater(), parent, false);
            return new PlaylistViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull PlaylistViewHolder holder, int position) {
            Playlist playlist = mPlaylist.get(position);
            holder.setupUI(playlist);
        }

        @Override
        public int getItemCount() {
            return mPlaylist.size();
        }

        class PlaylistViewHolder extends RecyclerView.ViewHolder {
            ListItemPlaylistBinding mBinding;
            public PlaylistViewHolder(ListItemPlaylistBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void setupUI(Playlist playlist) {
                mBinding.textViewArtistName.setText(playlist.getArtistName());
                mBinding.textViewCollectionName.setText(playlist.getCollectionName());
                mBinding.textViewGenre.setText(playlist.getGenreList().toString());
                mBinding.textViewReleaseDate.setText(playlist.getReleaseDate());


                if (db.entryDao().findById(playlist.dbID) == null) {
                    mBinding.imageViewFavorite.setImageResource(R.drawable.ic_add);
                } else {
                    mBinding.imageViewFavorite.setImageResource(R.drawable.ic_remove);
                }

                Picasso.get().load(playlist.getArtworkUrl()).into(mBinding.imageViewAlbumCover);

                mBinding.imageViewFavorite.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (db.entryDao().findById(playlist.dbID) == null) {
                            db.entryDao().insertAll(new PlaylistEntry(playlist.dbID, playlist.artworkUrl, playlist.collectionName, playlist.artistName, playlist.releaseDate, playlist.genreList.toString()));
                            mBinding.imageViewFavorite.setImageResource(R.drawable.ic_remove);
                            playlist.setFavorite(true);
                            adapter.notifyDataSetChanged();
                        } else {
                            PlaylistEntry playlistEntry = db.entryDao().findById(playlist.dbID);
                            db.entryDao().delete(playlistEntry);
                            mBinding.imageViewFavorite.setImageResource(R.drawable.ic_add);
                        }



                        Log.d("TAG", "Playlist added");
                    }
                });
            }
        }
    }
}
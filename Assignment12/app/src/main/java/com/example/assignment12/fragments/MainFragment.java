package com.example.assignment12.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.assignment12.AppDatabase;
import com.example.assignment12.LogEntry;
import com.example.assignment12.databinding.FragmentMainBinding;
import com.example.assignment12.databinding.EntryListItemBinding;

import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MainFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class MainFragment extends Fragment {

    RecyclerView recyclerView;
    private List<LogEntry> mEntries;
    FragmentMainBinding binding;
    AppDatabase db;

    public MainFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        db = Room.databaseBuilder(getContext(), AppDatabase.class, "task.db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentMainBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    EntryAdapter entryAdapter;
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mEntries = db.entryDao().getAll();

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        entryAdapter = new EntryAdapter();
        recyclerView.setAdapter(entryAdapter);

        binding.buttonAddLog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goToAddLog();
            }
        });


    }

    EntryListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (EntryListener) context;
    }

    public interface EntryListener {
        void goToEntryDetails(LogEntry logEntry);
        void deleteEntry(LogEntry logEntry);
        void goToAddLog();
    }


    class EntryAdapter extends RecyclerView.Adapter<EntryAdapter.EntryViewHolder> {


        @NonNull
        @Override
        public EntryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            EntryListItemBinding binding = EntryListItemBinding.inflate(getLayoutInflater(), parent, false);

            return new EntryViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull EntryViewHolder holder, int position) {
            LogEntry logEntry = mEntries.get(position);
            holder.setupUI(logEntry);
        }

        @Override
        public int getItemCount() {
            return mEntries.size();
        }

        class EntryViewHolder extends RecyclerView.ViewHolder {
            EntryListItemBinding mBinding;

            public EntryViewHolder(EntryListItemBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void setupUI(LogEntry logEntry) {
                mBinding.textViewName.setText("Name: " + logEntry.getName());
                mBinding.textViewDate.setText("Date: " + logEntry.getDateStr());
                mBinding.textViewSleepHours.setText("Sleep Hours: " + String.valueOf(logEntry.getSleepHours()));
                mBinding.textViewExerciseHours.setText("Excercise Hours: " + String.valueOf(logEntry.getExerciseHrs()));
                mBinding.textViewWeight.setText("Weight: " + String.valueOf(logEntry.getWeight()));
                mBinding.textViewSleepQuality.setText("Sleep Quality: " + String.valueOf(logEntry.getSleepQuality()));



                mBinding.imageView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.deleteEntry(logEntry);
                        mEntries = db.entryDao().getAll();
                        entryAdapter.notifyDataSetChanged();
                    }
                });

                mBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.goToEntryDetails(logEntry);
                    }
                });
            }

        }
    }
}
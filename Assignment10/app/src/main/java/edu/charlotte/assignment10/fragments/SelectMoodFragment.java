package edu.charlotte.assignment10.fragments;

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
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import edu.charlotte.assignment10.R;
import edu.charlotte.assignment10.databinding.FragmentSelectMoodBinding;
import edu.charlotte.assignment10.models.Data;
import edu.charlotte.assignment10.models.Mood;

public class SelectMoodFragment extends Fragment {
    public SelectMoodFragment() {
        // Required empty public constructor
    }

    FragmentSelectMoodBinding binding;

    ListView listView;

    MoodAdapter adapter;
    private Mood[] mMoods = Data.getMoods();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSelectMoodBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getActivity().setTitle("Select Mood");
        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.onMoodSelectionCancelled();
            }
        });

        listView = binding.listView;
        adapter = new MoodAdapter(getContext(), R.layout.list_item_mood, mMoods);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Mood mood = mMoods[position];
                mListener.onMoodSelected(mood);
            }
        });
    }

    SelectMoodListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof SelectMoodListener) {
            mListener = (SelectMoodListener) context;
        } else {
            throw new RuntimeException(context.toString() + " must implement SelectMoodListener");
        }
    }

    public interface SelectMoodListener {
        void onMoodSelected(Mood mood);
        void onMoodSelectionCancelled();
    }

    public class MoodAdapter extends ArrayAdapter<Mood> {

        public MoodAdapter(@NonNull Context context, int resource, Mood[] mMoods) {
            super(context, resource, mMoods);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_mood, parent, false);
            }

            Mood mood = getItem(position);

            ImageView imageView = convertView.findViewById(R.id.imageViewMood);
            TextView textView = convertView.findViewById(R.id.textViewMood);

            imageView.setImageResource(mood.getImageResourceId());
            textView.setText(mood.getName());

            return convertView;
        }
    }
}
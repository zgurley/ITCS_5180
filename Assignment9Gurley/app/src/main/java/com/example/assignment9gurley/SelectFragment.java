package com.example.assignment9gurley;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.example.assignment9gurley.databinding.FragmentSelectBinding;
import com.example.assignment9gurley.databinding.SelectListItemBinding;
import com.example.assignment9gurley.models.Data;
import com.example.assignment9gurley.models.Trivia;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link SelectFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class SelectFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    ArrayList<Trivia> mList = new ArrayList();

    FragmentSelectBinding binding;
    ListView listView;

    TriviaAdapter adapter;

    public SelectFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment SelectFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static SelectFragment newInstance(String param1, String param2) {
        SelectFragment fragment = new SelectFragment();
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

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentSelectBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mList = Data.getAllTrivias();
        listView = binding.ListView;

        adapter = new TriviaAdapter(requireContext(), R.layout.select_list_item, mList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Trivia trivia = mList.get(position);
                mListener.goToTrivia(trivia);

            }
        });

    }

    SelectFragmentListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (SelectFragmentListener) context;
    }

    public interface SelectFragmentListener {
        void goToTrivia(Trivia trivia);
    }

    class TriviaAdapter extends ArrayAdapter<Trivia> {
        SelectListItemBinding itemBinding;
        public TriviaAdapter(@NonNull Context context, int resource, @NonNull List<Trivia> objects) {

            super(context, resource, objects);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            SelectListItemBinding itemBinding;

            if (convertView == null) {
                itemBinding = SelectListItemBinding.inflate(LayoutInflater.from(getContext()), parent, false);
                convertView = itemBinding.getRoot();
                convertView.setTag(itemBinding);
            } else {
                itemBinding = (SelectListItemBinding) convertView.getTag();
            }
            Trivia trivia = getItem(position);

            itemBinding.textViewName.setText(trivia.getTitle());
            itemBinding.textViewDescription.setText(trivia.getDescription());

            return convertView;
        }
    }
}
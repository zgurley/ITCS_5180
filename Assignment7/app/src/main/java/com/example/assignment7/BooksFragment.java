package com.example.assignment7;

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
import android.widget.ListView;

import com.example.assignment7.databinding.FragmentBooksBinding;
import com.example.assignment7.databinding.FragmentGenresBinding;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link BooksFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class BooksFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM_genre = "genre";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String genre;

    FragmentBooksBinding binding;

    ListView listView;

    ArrayList<Book> bookList = new ArrayList<Book>();
    BookAdapter adapter;

    public BooksFragment() {
        // Required empty public constructor
    }

    public static BooksFragment newInstance(String genre) {
        BooksFragment fragment = new BooksFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM_genre, genre);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            genre = getArguments().getString(ARG_PARAM_genre);
        }

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentBooksBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getActivity().setTitle("Books");

        bookList = Data.getBooksByGenre(genre);

        binding.textViewGenre.setText(genre);
        binding.buttonBackToGenre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.goBackToGenre();
            }
        });

        listView = binding.listViewBook;
        adapter = new BookAdapter(requireContext(), R.layout.book_row_item, bookList);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Book currentBook = bookList.get(position);
                mListener.goToBook(currentBook);
            }
        });


    }

    BooksFragmentListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (BooksFragmentListener) context;
    }

    public interface BooksFragmentListener {
        void goToBook(Book book);
        void goBackToGenre();
    }
}
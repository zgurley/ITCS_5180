package com.example.assignment07;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class BookAdapter extends ArrayAdapter<Book> {
    public BookAdapter(@NonNull Context context, int resource, @NonNull List<Book> objects) {
        super(context, resource, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.book_row_item, parent, false);
        }

        Book book = getItem(position);

        TextView textViewTitle = convertView.findViewById(R.id.textViewBookTitle);
        TextView textViewAuthorName = convertView.findViewById(R.id.textViewAuthorName);
        TextView textViewGenre = convertView.findViewById(R.id.textViewBookGenre);
        TextView textViewYear = convertView.findViewById(R.id.textViewYear);

        textViewTitle.setText(book.getTitle());
        textViewAuthorName.setText(book.getAuthor());
        textViewGenre.setText(book.getGenre());
        textViewYear.setText(String.valueOf(book.getYear()));



        return convertView;
    }
}

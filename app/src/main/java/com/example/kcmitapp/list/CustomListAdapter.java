package com.example.kcmitapp.list;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.kcmitapp.R;

import java.util.ArrayList;

public class CustomListAdapter extends ArrayAdapter<Movie> {
    private ArrayList<Movie> movieArrayList;
    private Activity context;

    public CustomListAdapter(@NonNull Activity context, ArrayList<Movie> movieArrayList) {
        super(context, R.layout.custom_list, movieArrayList);

        this.movieArrayList = movieArrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.custom_list, parent, false);

        TextView textViewTitle = view.findViewById(R.id.textViewMovieName);
        TextView textViewReleaseDate = view.findViewById(R.id.textViewReleaseDate);

        Movie movie = movieArrayList.get(position);

        textViewTitle.setText(movie.getTitle());
        textViewReleaseDate.setText(movie.getReleaseDate());

        return view;
    }
}

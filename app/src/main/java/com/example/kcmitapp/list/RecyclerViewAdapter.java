package com.example.kcmitapp.list;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kcmitapp.R;

import java.util.ArrayList;

public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerViewAdapter.CustomViewHolder> {

    private ArrayList<Movie> movieArrayList;

    public RecyclerViewAdapter(ArrayList<Movie> movieArrayList) {
        this.movieArrayList = movieArrayList;

        System.out.println("list of array list "+movieArrayList.size());
        System.out.println("list of array list "+movieArrayList);
    }

    @NonNull
    @Override
    public RecyclerViewAdapter.CustomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_list, parent, false);
        return new CustomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerViewAdapter.CustomViewHolder holder, int position) {
        Movie movie = movieArrayList.get(position);

        System.out.println("movie title"+movie.getTitle());
        System.out.println("release date"+movie.getReleaseDate());

        holder.textViewMovieName.setText(movie.getTitle());
        holder.textViewReleaseDate.setText(movie.getReleaseDate());
    }

    @Override
    public int getItemCount() {
        System.out.println("size of a list"+movieArrayList.size());
        return movieArrayList.size();
    }

    public class CustomViewHolder extends RecyclerView.ViewHolder {
        TextView textViewMovieName, textViewReleaseDate;

        public CustomViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewMovieName = itemView.findViewById(R.id.textViewMovieName);
            textViewReleaseDate = itemView.findViewById(R.id.textViewReleaseDate);
        }
    }
}

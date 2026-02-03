package com.example.kcmitapp.database;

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

public class CustomDatabaseAdapter extends ArrayAdapter<Student> {

    private ArrayList<Student> studentArrayList;


    public CustomDatabaseAdapter(Context context, ArrayList<Student> arrayList) {
        super(context, R.layout.custom_list, arrayList);
        this.studentArrayList = arrayList;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_list, parent, false);
        TextView textViewStudentName = view.findViewById(R.id.textViewMovieName);
        TextView textViewSubject = view.findViewById(R.id.textViewReleaseDate);

        textViewStudentName.setText(studentArrayList.get(position).getName());
        textViewSubject.setText(studentArrayList.get(position).getSubject());

        return view;
    }
}

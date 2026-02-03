package com.example.kcmitapp.list;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.kcmitapp.R;

public class GridActivity extends AppCompatActivity {
    GridView gridView;

    private String[] data = {"Ayush", "Biju", "Manish", "Ujwal", "Tansen,"
            , "Sushant", "Afroj", "Aanant", "Ayush", "Biju", "Manish", "Ujwal", "Tansen," + "Sushant", "Afroj", "Aanant"};

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grid);
        gridView = findViewById(R.id.gridView);

        ArrayAdapter arrayAdapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, data);
        gridView.setAdapter(arrayAdapter);

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                Toast.makeText(GridActivity.this, data[position], Toast.LENGTH_SHORT).show();
            }
        });
    }
}

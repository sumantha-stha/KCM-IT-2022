package com.example.kcmitapp.database;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.kcmitapp.R;

import java.util.ArrayList;

public class SqLiteActivity extends AppCompatActivity {
    private EditText editTextId, editTextFullName, editTextSubject;
    private Button buttonClear, buttonSubmit, buttonUpdate, buttonDelete;

    private ListView listView;

    private SqLiteHelperClass sqLiteHelperClass;

    private CustomDatabaseAdapter databaseAdapter;

    private ArrayList<Student> studentArrayList;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_sq_lite);
        initializeWidgets();
        handleSubmitClick();
        fetchDataFromDatabase();
        listViewItemClickListener();
        buttonUpdateClickListener();
    }

    private void buttonUpdateClickListener() {
        buttonUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Student student = new Student();
                student.setId(Integer.parseInt(editTextId.getText().toString()));
                student.setName(editTextFullName.getText().toString());
                student.setSubject(editTextSubject.getText().toString());

                long rowId = sqLiteHelperClass.updateStudent(student);

                if (rowId != -1) {
                    clearEditText();
                    fetchDataFromDatabase();
                } else {
                    Toast.makeText(SqLiteActivity.this, "Error updating data from database", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void listViewItemClickListener() {
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Student student = studentArrayList.get(i);
                editTextId.setText(String.valueOf(student.getId()));
                editTextFullName.setText(student.getName());
                editTextSubject.setText(student.getSubject());
            }
        });
    }

    private void handleSubmitClick() {
        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (editTextId.getText().toString().isEmpty()) {
                    editTextId.setError("Field cannot be empty");
                } else if (editTextFullName.getText().toString().isEmpty()) {
                    editTextFullName.setError("Field cannot be empty");
                } else if (editTextSubject.getText().toString().isEmpty()) {
                    editTextSubject.setError("Field cannot be empty");
                } else {
                    saveStudentDataInDB(editTextFullName.getText().toString(),
                            editTextSubject.getText().toString());
                }
            }
        });
    }

    private void saveStudentDataInDB(String fullName, String subject) {
        Student student = new Student();
        student.setName(fullName);
        student.setSubject(subject);

        long rowId = sqLiteHelperClass.insert(student);
        if (rowId != -1) {
            clearEditText();
            fetchDataFromDatabase();
        } else {
            Toast.makeText(this, "Error saving data in database", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearEditText() {
        editTextId.setText("");
        editTextFullName.setText("");
        editTextSubject.setText("");
    }

    private void fetchDataFromDatabase() {
        studentArrayList = sqLiteHelperClass.getAllStudentList();
        if (!studentArrayList.isEmpty()) {
            for (int i = 0; i < studentArrayList.size(); i++) {
                Log.i("TAG", "fetchDataFromDatabase: " + studentArrayList.get(i).getId());
                Log.i("TAG", "fetchDataFromDatabase: " + studentArrayList.get(i).getName());
                Log.i("TAG", "fetchDataFromDatabase: " + studentArrayList.get(i).getSubject());
            }

            databaseAdapter = new CustomDatabaseAdapter(this, studentArrayList);
            listView.setAdapter(databaseAdapter);
        }
    }

    private void initializeWidgets() {
        editTextId = findViewById(R.id.editTextId);
        editTextFullName = findViewById(R.id.editTextFullName);
        editTextSubject = findViewById(R.id.editTextSubject);

        listView = findViewById(R.id.listView);

        buttonClear = findViewById(R.id.buttonClear);
        buttonSubmit = findViewById(R.id.buttonSubmit);
        buttonUpdate = findViewById(R.id.buttonUpdate);
        buttonDelete = findViewById(R.id.buttonDelete);

        sqLiteHelperClass = new SqLiteHelperClass(SqLiteActivity.this);
    }
}

package com.example.kcmitapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class SqLiteHelperClass extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "student.db";

    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "student";
    private static final String FULL_NAME = "full_name";
    private static final String SUBJECT = "subject";

    private static final String CREATE_TABLE_QUERY = "CREATE TABLE student ( id INTEGER PRIMARY KEY AUTOINCREMENT, " + "full_name Text, subject Text )";

    private static final String DROP_TABLE_QUERY = "DROP TABLE IF EXISTS student";

    public SqLiteHelperClass(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(CREATE_TABLE_QUERY);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL(DROP_TABLE_QUERY);
        onCreate(sqLiteDatabase);
    }


    public long insert(Student student) {
        SQLiteDatabase database = this.getReadableDatabase();

        ContentValues contentValues = new ContentValues();

        contentValues.put(FULL_NAME, student.getName());
        contentValues.put(SUBJECT, student.getSubject());

        return database.insert(TABLE_NAME, null, contentValues);
    }

    public ArrayList<Student> getAllStudentList() {
        SQLiteDatabase database = this.getReadableDatabase();
        Cursor cursor = database.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        ArrayList<Student> studentArrayList = new ArrayList<>();
        if (cursor.moveToFirst()) {
            while (cursor.moveToNext()) {
                Student student = new Student();

                student.setId(cursor.getInt(0));
                student.setName(cursor.getString(1));
                student.setSubject(cursor.getString(2));

                studentArrayList.add(student);
            }
        }

        cursor.close();
        return studentArrayList;
    }

    public int updateStudent(Student student) {
        SQLiteDatabase database = this.getReadableDatabase();

        ContentValues contentValues = new ContentValues();
        contentValues.put(FULL_NAME, student.getName());
        contentValues.put(SUBJECT, student.getSubject());

        int rowId = database.update(TABLE_NAME, contentValues, "id=?", new String[]{String.valueOf(student.getId())});

        database.close();
        return rowId;
    }

    public int delete(Student student) {
        SQLiteDatabase database = this.getReadableDatabase();

        int rowId = database.delete(TABLE_NAME, "id=?", new String[]{String.valueOf(student.getId())});

        database.close();
        return rowId;
    }
}

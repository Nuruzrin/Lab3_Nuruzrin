package com.example.lab3_nuruzrin;


import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateBiodataActivity extends AppCompatActivity {

    DataHelper dbHelper;
    EditText editTextName, editTextDob, editTextGender, editTextAddress;
    Button buttonUpdate;
    String originalName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_biodata);

        dbHelper = new DataHelper(this);

        editTextName = findViewById(R.id.editTextName);
        editTextDob = findViewById(R.id.editTextDob);
        editTextGender = findViewById(R.id.editTextGender);
        editTextAddress = findViewById(R.id.editTextAddress);
        buttonUpdate = findViewById(R.id.buttonUpdate);

        // Ambil nama asal dari intent
        Intent intent = getIntent();
        originalName = intent.getStringExtra("name");

        // Load data lama
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM biodata WHERE name = ?", new String[]{originalName});
        if (cursor.moveToFirst()) {
            editTextName.setText(cursor.getString(1));
            editTextDob.setText(cursor.getString(2));
            editTextGender.setText(cursor.getString(3));
            editTextAddress.setText(cursor.getString(4));
        }
        cursor.close();

        // Update bila klik button
        buttonUpdate.setOnClickListener(v -> {
            SQLiteDatabase dbUpdate = dbHelper.getWritableDatabase();
            dbUpdate.execSQL("UPDATE biodata SET " +
                            "name = ?, dob = ?, gender = ?, address = ? WHERE name = ?",
                    new Object[]{
                            editTextName.getText().toString(),
                            editTextDob.getText().toString(),
                            editTextGender.getText().toString(),
                            editTextAddress.getText().toString(),
                            originalName
                    });
            Toast.makeText(getApplicationContext(), "Data Successfully Updated", Toast.LENGTH_SHORT).show();
            MainActivity.ma.RefreshList();
            finish();
        });
    }
}


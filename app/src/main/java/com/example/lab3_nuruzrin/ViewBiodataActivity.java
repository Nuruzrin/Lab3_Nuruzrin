package com.example.lab3_nuruzrin;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ViewBiodataActivity extends AppCompatActivity {

    DataHelper dbHelper;
    TextView textViewId, textViewName, textViewDob, textViewGender, textViewAddress;
    Button buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_biodata);

        dbHelper = new DataHelper(this);

        textViewId = findViewById(R.id.textViewId);
        textViewName = findViewById(R.id.textViewName);
        textViewDob = findViewById(R.id.textViewDob);
        textViewGender = findViewById(R.id.textViewGender);
        textViewAddress = findViewById(R.id.textViewAddress);
        buttonBack = findViewById(R.id.buttonBack);

        // Ambil "name" dari Intent (dihantar dari MainActivity)
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");

        // Query database untuk rekod ini
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM biodata WHERE name = ?", new String[]{name});
        if (cursor.moveToFirst()) {
            textViewId.setText(cursor.getString(0));      // no
            textViewName.setText(cursor.getString(1));    // name
            textViewDob.setText(cursor.getString(2));     // dob
            textViewGender.setText(cursor.getString(3));  // gender
            textViewAddress.setText(cursor.getString(4)); // address
        }
        cursor.close();

        buttonBack.setOnClickListener(v -> finish());
    }
}

package com.example.lab3_nuruzrin;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab3_nuruzrin.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    public static MainActivity ma;
    private ActivityMainBinding binding;

    String[] register;
    ListView listView1;
    protected Cursor cursor;
    DataHelper dbcenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        // FloatingActionButton opens CreateBiodataActivity
        binding.fab.setOnClickListener(view -> {
            startActivity(new Intent(MainActivity.this, CreateBiodataActivity.class));
        });

        ma = this;
        dbcenter = new DataHelper(this);
        RefreshList();
    }

    public void RefreshList() {
        SQLiteDatabase db = dbcenter.getReadableDatabase();
        cursor = db.rawQuery("SELECT * FROM biodata", null);

        if (cursor.getCount() > 0) {
            register = new String[cursor.getCount()];
            cursor.moveToFirst();
            for (int cc = 0; cc < cursor.getCount(); cc++) {
                cursor.moveToPosition(cc);
                // Show ID and Name together
                register[cc] = cursor.getString(0) + " - " + cursor.getString(1);
            }
            listView1 = findViewById(R.id.listView1);
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, register);
            listView1.setAdapter(adapter);
            adapter.notifyDataSetChanged();

            // attach click listener to listView
            listView1.setOnItemClickListener((parent, view, position, id) -> {
                final String selection = register[position];
                final CharSequence[] dialogitem = {"View Biodata", "Update Biodata", "Delete Biodata"};
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Selection");
                builder.setItems(dialogitem, (dialog, item) -> {
                    switch (item) {
                        case 0:
                            Intent i = new Intent(getApplicationContext(), ViewBiodataActivity.class);
                            i.putExtra("name", selection);
                            startActivity(i);
                            break;
                        case 1:
                            Intent in = new Intent(getApplicationContext(), UpdateBiodataActivity.class);
                            in.putExtra("name", selection);
                            startActivity(in);
                            break;
                        case 2:
                            SQLiteDatabase dbDel = dbcenter.getWritableDatabase();
                            dbDel.execSQL("DELETE FROM biodata WHERE name = '" + selection.split(" - ")[1] + "'");
                            Toast.makeText(getApplicationContext(), "Data Successfully Removed", Toast.LENGTH_SHORT).show();
                            RefreshList();
                            break;
                    }
                });
                builder.create().show();
            });
        }
        cursor.close();
    }
}





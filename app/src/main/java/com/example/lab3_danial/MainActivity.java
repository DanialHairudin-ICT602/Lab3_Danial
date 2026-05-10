package com.example.lab3_danial;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    String[] register;
    int[] biodataIds;

    ListView ListView01;
    FloatingActionButton fabAdd;

    protected Cursor cursor;
    DataHelper dbcenter;

    public static MainActivity ma;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ma = this;
        dbcenter = new DataHelper(this);

        ListView01 = findViewById(R.id.listView1);
        fabAdd = findViewById(R.id.fabAdd);

        fabAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, CreateBiodataActivity.class);
                startActivity(intent);
            }
        });

        RefreshList();
    }

    public void RefreshList() {
        SQLiteDatabase db = dbcenter.getReadableDatabase();

        cursor = db.rawQuery("SELECT * FROM biodata", null);

        register = new String[cursor.getCount()];
        biodataIds = new int[cursor.getCount()];

        cursor.moveToFirst();

        for (int cc = 0; cc < cursor.getCount(); cc++) {
            cursor.moveToPosition(cc);

            biodataIds[cc] = cursor.getInt(0);
            register[cc] = cursor.getString(1);
        }

        ListView01.setAdapter(new ArrayAdapter<String>(
                this,
                android.R.layout.simple_list_item_1,
                register
        ));

        ListView01.setSelected(true);

        ListView01.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {

                final String selectionName = register[position];
                final int selectionId = biodataIds[position];

                final CharSequence[] dialogitem = {
                        "View Biodata",
                        "Update Biodata",
                        "Delete Biodata"
                };

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Selection");

                builder.setItems(dialogitem, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int item) {

                        switch (item) {
                            case 0:
                                Intent viewIntent = new Intent(getApplicationContext(), ViewBiodataActivity.class);
                                viewIntent.putExtra("no", selectionId);
                                startActivity(viewIntent);
                                break;

                            case 1:
                                Intent updateIntent = new Intent(getApplicationContext(), UpdateBiodataActivity.class);
                                updateIntent.putExtra("no", selectionId);
                                startActivity(updateIntent);
                                break;

                            case 2:
                                SQLiteDatabase db = dbcenter.getWritableDatabase();
                                db.execSQL("DELETE FROM biodata WHERE no = " + selectionId);

                                Toast.makeText(
                                        getApplicationContext(),
                                        "Data Successfully Removed",
                                        Toast.LENGTH_SHORT
                                ).show();

                                RefreshList();
                                break;
                        }
                    }
                });

                builder.create().show();
            }
        });

        if (ListView01.getAdapter() != null) {
            ((ArrayAdapter<?>) ListView01.getAdapter()).notifyDataSetInvalidated();
        }

        cursor.close();
    }
}
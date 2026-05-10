package com.example.lab3_danial;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ViewBiodataActivity extends AppCompatActivity {

    DataHelper dbHelper;

    TextView textId, textName, textDob, textGender, textAddress;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_biodata);

        dbHelper = new DataHelper(this);

        textId = findViewById(R.id.textViewId);
        textName = findViewById(R.id.textViewName);
        textDob = findViewById(R.id.textViewDob);
        textGender = findViewById(R.id.textViewGender);
        textAddress = findViewById(R.id.textViewAddress);
        btnBack = findViewById(R.id.buttonBack);

        int selectedId = getIntent().getIntExtra("no", -1);

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM biodata WHERE no = " + selectedId,
                null
        );

        if (cursor.moveToFirst()) {
            textId.setText(cursor.getString(0));
            textName.setText(cursor.getString(1));
            textDob.setText(cursor.getString(2));
            textGender.setText(cursor.getString(3));
            textAddress.setText(cursor.getString(4));
        }

        cursor.close();

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
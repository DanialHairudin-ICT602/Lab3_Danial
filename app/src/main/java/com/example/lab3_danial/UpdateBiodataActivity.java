package com.example.lab3_danial;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateBiodataActivity extends AppCompatActivity {

    protected Cursor cursor;
    DataHelper dbHelper;

    Button buttonUpdate, buttonBack;
    EditText textId, textName, textDob, textGender, textAddress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_biodata);

        dbHelper = new DataHelper(this);

        textId = findViewById(R.id.editTextId);
        textName = findViewById(R.id.editTextName);
        textDob = findViewById(R.id.editTextDob);
        textGender = findViewById(R.id.editTextGender);
        textAddress = findViewById(R.id.editTextAddress);

        buttonUpdate = findViewById(R.id.buttonUpdate);
        buttonBack = findViewById(R.id.buttonBack);

        int selectedId = getIntent().getIntExtra("no", -1);

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        cursor = db.rawQuery(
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

        buttonUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String id = textId.getText().toString().trim();
                String name = textName.getText().toString().trim();
                String dob = textDob.getText().toString().trim();
                String gender = textGender.getText().toString().trim();
                String address = textAddress.getText().toString().trim();

                if (name.isEmpty() || dob.isEmpty() || gender.isEmpty() || address.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                SQLiteDatabase db = dbHelper.getWritableDatabase();

                db.execSQL("UPDATE biodata SET " +
                        "name = '" + name + "', " +
                        "dob = '" + dob + "', " +
                        "gender = '" + gender + "', " +
                        "address = '" + address + "' " +
                        "WHERE no = '" + id + "'");

                Toast.makeText(getApplicationContext(), "Data Successfully Updated", Toast.LENGTH_SHORT).show();

                MainActivity.ma.RefreshList();
                finish();
            }
        });

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
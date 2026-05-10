package com.example.lab3_danial;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CreateBiodataActivity extends AppCompatActivity {

    DataHelper dbHelper;

    EditText textId, textName, textDob, textGender, textAddress;
    Button btnSave, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_biodata);

        dbHelper = new DataHelper(this);

        textId = findViewById(R.id.editTextId);
        textName = findViewById(R.id.editTextName);
        textDob = findViewById(R.id.editTextDob);
        textGender = findViewById(R.id.editTextGender);
        textAddress = findViewById(R.id.editTextAddress);

        btnSave = findViewById(R.id.buttonSave);
        btnBack = findViewById(R.id.buttonBack);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String id = textId.getText().toString().trim();
                String name = textName.getText().toString().trim();
                String dob = textDob.getText().toString().trim();
                String gender = textGender.getText().toString().trim();
                String address = textAddress.getText().toString().trim();

                if (id.isEmpty() || name.isEmpty() || dob.isEmpty() || gender.isEmpty() || address.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                SQLiteDatabase db = dbHelper.getWritableDatabase();

                try {
                    db.execSQL("INSERT INTO biodata(no, name, dob, gender, address) VALUES('" +
                            id + "','" +
                            name + "','" +
                            dob + "','" +
                            gender + "','" +
                            address + "')");

                    Toast.makeText(getApplicationContext(), "Data Successfully Added", Toast.LENGTH_SHORT).show();

                    MainActivity.ma.RefreshList();
                    finish();

                } catch (Exception e) {
                    Toast.makeText(getApplicationContext(), "ID already exists or data invalid", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
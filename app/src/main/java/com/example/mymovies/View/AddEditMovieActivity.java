package com.example.mymovies.View;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mymovies.R;

public class AddEditMovieActivity extends AppCompatActivity {

    private EditText etTitle, etGenre, etYear;
    private Button btnSave;
    private int position = -1; // -1 = إضافة جديدة

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_movie);

        etTitle = findViewById(R.id.etTitle);
        etGenre = findViewById(R.id.etGenre);
        etYear = findViewById(R.id.etYear);
        btnSave = findViewById(R.id.btnSave);

        // لو جاينا بيانات للتعديل
        Intent intent = getIntent();
        if (intent.hasExtra("title")) {
            etTitle.setText(intent.getStringExtra("title"));
            etGenre.setText(intent.getStringExtra("genre"));
            etYear.setText(intent.getStringExtra("year"));
            position = intent.getIntExtra("position", -1);
        }

        btnSave.setOnClickListener(v -> {
            Intent data = new Intent();
            data.putExtra("title", etTitle.getText().toString());
            data.putExtra("genre", etGenre.getText().toString());
            data.putExtra("year", etYear.getText().toString());
            data.putExtra("position", position);
            setResult(RESULT_OK, data);
            finish();
        });
    }
}

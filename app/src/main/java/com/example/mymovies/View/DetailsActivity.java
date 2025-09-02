 package com.example.mymovies.View;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mymovies.R;

public class DetailsActivity extends AppCompatActivity {

    private TextView title , genre ,year ;
    private ImageView imageView;
    private Bundle extras;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_details);

        // الجزء الخاص بالـ insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;  // لازم يكون آخر سطر داخل الليسنر
        });

        // هنا الكود ييجي بعد الليسنر
        title = findViewById(R.id.mytitle);
        year = findViewById(R.id.myyear);
        genre = findViewById(R.id.mygenre);
        imageView = findViewById(R.id.imageView);

        // لازم تسند قيمة للـ extras
        extras = getIntent().getExtras();

        if (extras != null) {
            title.setText(extras.getString("title"));
            year.setText(extras.getString("year"));
            genre.setText(extras.getString("genre"));
            imageView.setImageResource(extras.getInt("image"));
        }
    }

    }

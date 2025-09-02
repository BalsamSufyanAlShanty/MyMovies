package com.example.mymovies;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.mymovies.Model.Movie;
import com.example.mymovies.controller.MoviesAdapter;
import com.example.mymovies.R;

import java.util.ArrayList;
import java.util.List;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import android.content.Intent;

import com.example.mymovies.View.AddEditMovieActivity;
import android.widget.TextView;


public class MainActivity extends AppCompatActivity {

    private List<Movie> movieList = new ArrayList<>();
    private RecyclerView recyclerView;
    private MoviesAdapter moviesAdapter;

    private boolean isLinearLayout = true;  // الحالة الافتراضية
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "layout_prefs";
    private static final String KEY_LAYOUT = "isLinear";
    private TextView tvLastMovie; // ✅ مكان عرض آخر فيلم


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ✅ تعريف TextView لعرض آخر فيلم
        tvLastMovie = findViewById(R.id.tv_last_movie);

        FloatingActionButton fab = findViewById(R.id.fab_add);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditMovieActivity.class);
            startActivityForResult(intent, 100); // 100 = كود الإضافة
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        recyclerView = findViewById(R.id.recyclereview);

        moviesAdapter = new MoviesAdapter(this, movieList);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(moviesAdapter);

        // 📌 عند الضغط على فيلم
        moviesAdapter.setOnItemClickListener((movie, index) -> {
            SharedPreferences lastMoviePrefs = getSharedPreferences("last_movie_prefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = lastMoviePrefs.edit();
            editor.putString("last_title", movie.getTitle());
            editor.putString("last_year", movie.getYear());
            editor.apply();

            tvLastMovie.setText("Last watched: " + movie.getTitle() + " (" + movie.getYear() + ")");

            Intent intent = new Intent(MainActivity.this, AddEditMovieActivity.class);
            intent.putExtra("title", movie.getTitle());
            intent.putExtra("genre", movie.getGenre());
            intent.putExtra("year", movie.getYear());
            intent.putExtra("position", index);
            startActivityForResult(intent, 200); // 200 = كود التعديل
        });

        // 📌 عند الضغط المطوّل للحذف
        moviesAdapter.setOnItemLongClickListener((movie, index) -> {
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Delete Movie")
                    .setMessage("Are you sure you want to delete \"" + movie.getTitle() + "\"?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        movieList.remove(index);
                        moviesAdapter.notifyItemRemoved(index);

                        // ✅ Toast عند الحذف
                        Toast.makeText(MainActivity.this, "تم حذف الفيلم", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        // تحميل آخر اختيار محفوظ (Layout)
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        isLinearLayout = sharedPreferences.getBoolean(KEY_LAYOUT, true);

        setLayoutManager();
        MoviesData();

        SharedPreferences lastMoviePrefs = getSharedPreferences("last_movie_prefs", MODE_PRIVATE);
        String lastTitle = lastMoviePrefs.getString("last_title", null);

        if (lastTitle != null) {
            String lastYear = lastMoviePrefs.getString("last_year", "");
            tvLastMovie.setText("Last watched: " + lastTitle + " (" + lastYear + ")");
        } else {
            tvLastMovie.setText("Last watched: none");
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);

        MenuItem item = menu.findItem(R.id.action_toggle_layout);
        if (isLinearLayout) {
            item.setIcon(R.drawable.ic_grid_view);
        } else {
            item.setIcon(R.drawable.ic_view_list);
        }
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_toggle_layout) {
            isLinearLayout = !isLinearLayout;

            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean(KEY_LAYOUT, isLinearLayout);
            editor.apply();

            setLayoutManager();

            if (isLinearLayout) {
                item.setIcon(R.drawable.ic_grid_view);
            } else {
                item.setIcon(R.drawable.ic_view_list);
            }
            return true;

        } else if (item.getItemId() == R.id.action_trailer) {
            if (!movieList.isEmpty()) {
                // آخر فيلم تمت مشاهدته (مخزن في SharedPreferences)
                SharedPreferences lastMoviePrefs = getSharedPreferences("last_movie_prefs", MODE_PRIVATE);
                String lastTitle = lastMoviePrefs.getString("last_title", null);

                if (lastTitle != null) {
                    // 🔹 Implicit Intent للبحث عن Trailer الفيلم
                    String url = "https://www.youtube.com/results?search_query=" + lastTitle + "+trailer";
                    Intent intent = new Intent(Intent.ACTION_VIEW, android.net.Uri.parse(url));
                    startActivity(intent);
                } else {
                    Toast.makeText(this, "لم يتم اختيار أي فيلم بعد", Toast.LENGTH_SHORT).show();
                }
            }
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void MoviesData() {
        movieList.add(new Movie("Bride of prey", "Action | Adventure | Crime", "2020", R.drawable.a1));
        movieList.add(new Movie("The Lodge", "Drama | Horror | Thriller", "2019", R.drawable.a2));
        movieList.add(new Movie("Shikara", "Drama | History | Thriller", "2019", R.drawable.a3));
        movieList.add(new Movie("Malang", "Action | Romance", "2020", R.drawable.a4));
        movieList.add(new Movie("Come to Daddy", "Comedy | Horror | Thriller", "2022", R.drawable.a5));
        movieList.add(new Movie("And Then We Danced", "Drama | Romance", "2023", R.drawable.a6));
        movieList.add(new Movie("Legend of Defection", "Animation | Family | Fantasy", "2020", R.drawable.a7));
        movieList.add(new Movie("Wating for Anya", "War", "2024", R.drawable.a8));

        moviesAdapter.notifyDataSetChanged();
    }

    private void setLayoutManager() {
        RecyclerView.LayoutManager layoutManager;
        if (isLinearLayout) {
            layoutManager = new LinearLayoutManager(this);
        } else {
            layoutManager = new GridLayoutManager(this, 2);
        }
        recyclerView.setLayoutManager(layoutManager);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && data != null) {
            String title = data.getStringExtra("title");
            String genre = data.getStringExtra("genre");
            String year = data.getStringExtra("year");
            int position = data.getIntExtra("position", -1);

            if (requestCode == 100) { // إضافة جديدة
                movieList.add(new Movie(title, genre, year, R.drawable.a1));
                moviesAdapter.notifyItemInserted(movieList.size() - 1);

                // ✅ Toast عند الإضافة
                Toast.makeText(this, "تمت إضافة الفيلم بنجاح", Toast.LENGTH_SHORT).show();

            } else if (requestCode == 200 && position != -1) { // تعديل
                Movie movie = movieList.get(position);
                movie.setTitle(title);
                movie.setGenre(genre);
                movie.setYear(year);
                moviesAdapter.notifyItemChanged(position);

                // ✅ Toast عند التعديل
                Toast.makeText(this, "تم تعديل الفيلم", Toast.LENGTH_SHORT).show();
            }
        }
    }
}

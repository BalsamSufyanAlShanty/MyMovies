package com.example.mymovies.controller;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mymovies.Model.Movie;
import com.example.mymovies.R;
import com.example.mymovies.View.DetailsActivity;

import java.util.List;

public class MoviesAdapter extends RecyclerView.Adapter<MoviesAdapter.MyViewHolder> {

    private final List<Movie> moviesList;
    private Context context;

    // 🟢 واجهتين للاستماع للأحداث
    public interface OnItemClickListener {
        void onItemClick(Movie movie, int position);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Movie movie, int position);
    }

    private OnItemClickListener clickListener;
    private OnItemLongClickListener longClickListener;

    public MoviesAdapter(Context context, List<Movie> movieList) {
        this.moviesList = movieList;
        this.context = context;
    }

    // 🟢 setter للكليك العادي
    public void setOnItemClickListener(OnItemClickListener listener) {
        this.clickListener = listener;
    }

    // 🟢 setter للضغط الطويل
    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Movie movie = moviesList.get(position);

        holder.title.setText(movie.getTitle());
        holder.genre.setText(movie.getGenre());
        holder.year.setText(movie.getYear());
        holder.image.setImageResource(movie.getImage());

        // كليك على العنصر كامل
        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onItemClick(movie, position);
            }
        });

        // ضغط مطوّل على العنصر كامل → للحذف
        holder.itemView.setOnLongClickListener(v -> {
            if (longClickListener != null) {
                longClickListener.onItemLongClick(movie, position);
                return true;
            }
            return false;
        });

        // ✅ كليك على الصورة فقط → يفتح DetailsActivity + يحفظ آخر فيلم
        holder.image.setOnClickListener(v -> {
            // حفظ آخر فيلم في SharedPreferences
            SharedPreferences prefs = context.getSharedPreferences("last_movie_prefs", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("last_title", movie.getTitle());
            editor.putString("last_genre", movie.getGenre());
            editor.putString("last_year", movie.getYear());
            editor.putInt("last_image", movie.getImage());
            editor.apply();

            // فتح صفحة التفاصيل
            Intent intent = new Intent(context, DetailsActivity.class);
            intent.putExtra("title", movie.getTitle());
            intent.putExtra("genre", movie.getGenre());
            intent.putExtra("year", movie.getYear());
            intent.putExtra("image", movie.getImage());
            context.startActivity(intent);
        });
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.movie_list_rows, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public int getItemCount() {
        return moviesList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private final TextView title, genre, year;
        private final ImageView image;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.mytitle);
            year = itemView.findViewById(R.id.year);
            genre = itemView.findViewById(R.id.genre);
            image = itemView.findViewById(R.id.imageView2);
        }
    }
}

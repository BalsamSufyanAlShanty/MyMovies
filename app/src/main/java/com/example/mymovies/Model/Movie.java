package com.example.mymovies.Model;

public class Movie {
    private String title, genre, year;
    private int image; // ✅ خلي الصورة int عشان تستقبل R.drawable.xxx

    public Movie(String title, String genre, String year, int image) { // ✅ غيرتها من String لـ int
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.image = image;
    }

    public int getImage() { // ✅ ترجع int
        return image;
    }

    public void setImage(int image) { // ✅ برضو int
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}
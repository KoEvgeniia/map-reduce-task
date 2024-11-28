package ru.liga.library.model;

import java.math.BigDecimal;
import java.time.Duration;

public class AudioBook {
    private String title;
    private Author author;
    private Duration duration;
    private String genre;
    private BigDecimal rating;

    public AudioBook(String title, Author author, Duration duration, String genre, BigDecimal rating) {
        this.title = title;
        this.author = author;
        this.duration = duration;
        this.genre = genre;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Duration getDuration() {
        return duration;
    }

    public void setDuration(Duration duration) {
        this.duration = duration;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }
}

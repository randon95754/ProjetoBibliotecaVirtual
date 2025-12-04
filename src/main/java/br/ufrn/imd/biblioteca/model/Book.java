package br.ufrn.imd.biblioteca.model;

import javafx.beans.property.*;

public class Book {

    private final StringProperty title = new SimpleStringProperty();
    private final StringProperty author = new SimpleStringProperty();
    private final StringProperty genre = new SimpleStringProperty();
    private final IntegerProperty publicationYear = new SimpleIntegerProperty();
    private final ObjectProperty<ReadingStatus> status = new SimpleObjectProperty<>();

    public Book() {}

    public Book(String title, String author, String genre, int year, ReadingStatus status) {
        this.title.set(title);
        this.author.set(author);
        this.genre.set(genre);
        this.publicationYear.set(year);
        this.status.set(status);
    }

    // Getters / Setters padrão
    public String getTitle() { return title.get(); }
    public void setTitle(String v) { title.set(v); }
    public StringProperty titleProperty() { return title; }

    public String getAuthor() { return author.get(); }
    public void setAuthor(String v) { author.set(v); }
    public StringProperty authorProperty() { return author; }

    public String getGenre() { return genre.get(); }
    public void setGenre(String v) { genre.set(v); }
    public StringProperty genreProperty() { return genre; }

    public int getPublicationYear() { return publicationYear.get(); }
    public void setPublicationYear(int v) { publicationYear.set(v); }
    public IntegerProperty publicationYearProperty() { return publicationYear; }

    public ReadingStatus getStatus() { return status.get(); }
    public void setStatus(ReadingStatus v) { status.set(v); }
    public ObjectProperty<ReadingStatus> statusProperty() { return status; }

    @Override
    public String toString() {
        return getTitle() + " (" + getAuthor() + ")";
    }
}

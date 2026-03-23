package se.yrgo.domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(length = 20)
    private Long id;
    @Column(length = 20)
    private String title;
    @Column(length = 20)
    private String genre;
    @Column(length = 20)
    private int publicationYear;
    @ManyToMany(mappedBy = "books", cascade = CascadeType.PERSIST)

    private Set<Reader> readers = new HashSet<>();

    public Book() {
    }

    public Book(String title, String genre, Integer publicationYear) {
        this.title = title;
        this.genre = genre;
        this.publicationYear = publicationYear;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public Set<Reader> getReaders() {
        return readers;
    }

    public String getGenre() {
        return genre;
    }

    public String getTitle() {
        return title;
    }

    public String toString(){ return this.title + " " + this.genre + " " + this.publicationYear;}

}

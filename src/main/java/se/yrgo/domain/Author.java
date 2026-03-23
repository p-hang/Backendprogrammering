package se.yrgo.domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(length = 20)
    private Long id;
    @Column(length = 20)
    private String name;
    @Column(length = 20)
    private String nationality;
    @OneToMany(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "AUTHOR_FK")
    private Set<Book> books = new HashSet<>();

    public Author() {}
    public Author(String name, String nationality) {
        this.name = name;
        this.nationality = nationality;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    @Override
    public String toString() {
        return "Author: " + name;
    }
}

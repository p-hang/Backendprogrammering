package se.yrgo.domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Reader {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(length = 20)
    private Long id;
    @Column(length = 20)
    private String name;
    @Column(length = 20)
    private String email;
    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "READER_BOOK",
            joinColumns = @JoinColumn(name = "READER_FK"),
            inverseJoinColumns = @JoinColumn(name = "BOOK_FK")
    )
    private Set<Book> books = new HashSet<>();

    public Reader() {
    }

    public Reader(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Set<Book> getBooks() {
        return books;
    }

    public void setBooks(Set<Book> booksToRead) {
        this.books = booksToRead;
    }

    public void addBook(Book book) {
        this.books.add(book);
        book.getReaders().add(this);
    }

    @Override
    public String toString() {
        return "Reader: " + name + " with email: " + email;
    }
}

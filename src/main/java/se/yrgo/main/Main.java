package se.yrgo.main;

import jakarta.persistence.*;
import se.yrgo.domain.Author;
import se.yrgo.domain.Book;
import se.yrgo.domain.Reader;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("databaseConfig");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Author author1 = new Author("George Orwell", "British");
        Author author2 = new Author("Haruki Murakami", "Japanese");
        Author author3 = new Author("Chinua Achebe", "Nigerian");

        Book book1 = new Book("1984", "Dystopian", 1949);
        Book book2 = new Book("Animal Farm", "Political Satire", 1945);
        Book book3 = new Book("Norwegian Wood", "Fiction", 1987);
        Book book4 = new Book("Kafka on the Shore", "Fantasy", 2002);
        Book book5 = new Book("Things Fall Apart", "Historical Fiction", 1958);

        author1.addBook(book1);
        author1.addBook(book2);
        author2.addBook(book3);
        author2.addBook(book4);
        author3.addBook(book5);

        Reader reader1 = new Reader("Alice Johnson", "alice@example.com");
        Reader reader2 = new Reader("Bob Smith", "bob@example.com");
        Reader reader3 = new Reader("Charlie Brown", "charlie@example.com");

        reader1.getBooks().add(book1);
        reader1.getBooks().add(book2);
        reader2.getBooks().add(book3);
        reader2.getBooks().add(book4);
        reader3.getBooks().add(book5);

        em.persist(author1);
        em.persist(author2);
        em.persist(author3);

        em.persist(reader1);
        em.persist(reader2);
        em.persist(reader3);

        tx.commit();

// Uppgift 2: Hämta alla böcker av en specifik författare (JPQL)
        Query q = em.createQuery("select author.books from Author as author where author.name = 'George Orwell'");
        List<Book> bookWriteByGeorgeOrwell = q.getResultList();
        System.out.println("Uppgift 2:");
        for (Book book : bookWriteByGeorgeOrwell) {
            System.out.println(book);
        }

// Uppgift 3: Hämta alla läsare( readers) som har läst en viss bok (member of)

        Book book = em.find(Book.class, 2L);
        Query query = em.createQuery("select r from Reader as r where :book member of r.books");
        query.setParameter("book", book);
        List<Reader> resultReader = query.getResultList();
        System.out.println("Uppgift 3: ");
        for (Reader r : resultReader) {
            System.out.println(r);
        }

// Uppgift 4: Hämta författare vars böcker har lästs av minst en läsare (join)
        Query query4 = em.createQuery("select distinct a from Author a join a.books b join b.readers r");
        List<Author> resultAuthor = query4.getResultList();
        System.out.println("Uppgift 4:");
        for (Author a : resultAuthor) {
            System.out.println(a);
        }

// Uppgift 5: Räkna antalet böcker per författare (Aggregation Query)
        Query query5 = em.createQuery("select a.id, a.name, count(b) " + "from Author a join a.books b " + "group by a.id, a.name");
        List<Object[]> results = query5.getResultList();
        System.out.println("Uppgift 5:");
        for (Object[] o : results) {
            String authorName = (String) o[1];
            long bookCount = (Long) o[2];
            System.out.println("Author: " + authorName + "have written " + bookCount + " books");
        }

// Uppgift 6: Named Query - Hämta böcker efter genre
        List<Book> resultBookByGenre = em.createNamedQuery("searchBookByGenre", Book.class).setParameter("genre", "Fiction").getResultList();
        System.out.println("Uppgift 6: ");
        for (Book b : resultBookByGenre) {
            System.out.println(b);
        }
        em.close();
        emf.close();
    }
}
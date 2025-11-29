package com.example.demo.repository;

import com.example.demo.model.Book;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public List<Book> getAllBook(String search) {
        if (search == null || search.isEmpty()) {
            return entityManager.createQuery("select b from Book b", Book.class).getResultList();
        }
        else {
            return entityManager.createQuery("SELECT b FROM Book b WHERE b.title like :search or b.author like :search",Book.class)
                    .setParameter("search", "%" + search + "%").getResultList();
        }

    }

    public boolean deleteById(int id) {
        Book book = entityManager.find(Book.class, id);
        entityManager.remove(book);
        return true;
    }

    public Book findById(int id) {
        return entityManager.find(Book.class, id);
    }

    public Book updateById(Book book, int id) {
        Book oldBook = entityManager.find(Book.class, id);
        if (oldBook != null) {
            book.setId(oldBook.getId());
            entityManager.merge(book);
        }
        return book;
    }

    public Book save(Book book) {
        entityManager.persist(book);
        return book;
    }
}

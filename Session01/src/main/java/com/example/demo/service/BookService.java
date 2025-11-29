package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBook(String search) {
       return bookRepository.getAllBook(search);
    }

    public boolean deleteById(int id) {
        return bookRepository.deleteById(id);
    }

    public Book findById(int id) {
        return bookRepository.findById(id);
    }

    public Book updateById(Book book, int id) {
        return bookRepository.updateById(book,id);
    }

    public Book save(Book book) {
        return bookRepository.save(book);
    }
}

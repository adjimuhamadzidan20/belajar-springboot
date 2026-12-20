package com.bookstore.belajar_springboot;

// import java.util.LinkedList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BookService {

    // private final List<Book> books = new LinkedList<>();
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAll() {
        // return books;
        return bookRepository.findAll();
    }

    public void save(Book book) {
        // books.add(book);
        bookRepository.save(book);
    }

    public Book findById(Long id) {
        return bookRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Buku tidak ditemukan"));
    }
    
}

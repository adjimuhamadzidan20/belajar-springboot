package com.bookstore.belajar_springboot;

// import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("bookstore")
@RequiredArgsConstructor

public class BookstoreController {
    // singleton
    private final BookService bookService;
    // public BookstoreController(BookService bookService) {
    //     this.bookService = bookService;
    // }

    // pakai response entity
    @GetMapping("/halaman-buku1")
    public ResponseEntity<String> getBooks() {
        return ResponseEntity.status(HttpStatus.ACCEPTED)
        .header("x-app", "bookstore")
        .body("Halaman pertama..");
    }

    // pakai response status
    @GetMapping("/halaman-buku2")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<Book> getBooks2() {
        return List.of(
            new Book("Pemrograman Web Dasar", "Jubile Enterprise"), 
            new Book("Pemrograman PHP", "Jubile Enterprise"),
            new Book("Sejarah", "Jubile Enterprise")
        );
    }

    // GET mapping
    @GetMapping()
    public List<Book> index() {
        // return "Book title: " + title + " | "+ author;
        return bookService.findAll();
    }

    // POST mapping
    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> store(@RequestBody @Valid Book book) {
        // return "Book title: " + book.getTitle() + " | "+ book.getAuthor();
        bookService.save(book);

        // keterangan pesan berhasil
        return Map.of(
            "message", "Buku berhasil ditambahkan..",
            "title", book.getTitle()
        );    
    }   

    // Menggunakan parameter
    @GetMapping("{id}")
    public Book show(@PathVariable Long id) {
        return bookService.findById(id);
    }
}

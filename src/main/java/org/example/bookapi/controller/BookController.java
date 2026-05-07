package org.example.bookapi.controller;

import org.example.bookapi.entity.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/books")    // --------> base url i.e., this is fixed
public class BookController {
    private Map<Long, Book> bookDB = new HashMap<>();

    private long c = 1;

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks(){       // ResponseEntity is class to wrap responses
          return ResponseEntity.ok(new ArrayList<>(bookDB.values()));     // always should be wrap within this ResponseEntity
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book){
        bookDB.put(book.getId(),book);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getByBookId(@PathVariable Long id){
        Book book = bookDB.get(id);
        if(book == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return  ResponseEntity.ok(book);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateBook(@PathVariable Long id, @RequestBody Book book){
        Book existing = bookDB.get(id);
        if(book == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        bookDB.put(id,book);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/{id}/price")
    public ResponseEntity<Book> updatePrice(@PathVariable Long id, @RequestBody Double newPrice){
        Book existing = bookDB.get(id);
        if(existing == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        existing.setPrice(newPrice);
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Book> updatePrice(@PathVariable Long id){
        Book existing = bookDB.remove(id);
        if(existing == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        bookDB.put(id,existing);
        return ResponseEntity.ok(existing);
    }
}

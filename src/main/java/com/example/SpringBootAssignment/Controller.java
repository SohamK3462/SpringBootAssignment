package com.example.SpringBootAssignment;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class Controller {
     BookService service =new BookService();

    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks(){
        return ResponseEntity.status(200).body(service.getAllBooks());
    }

    @GetMapping("/book/{id}")
    public ResponseEntity<Book> getBook(@PathVariable int id)
    {
        return ResponseEntity.status(200).body(service.getBook(id));
    }

    @PostMapping("/book")
    public ResponseEntity<Book> addBook(@RequestBody Book book)
    {
        return ResponseEntity.status(200).body(service.newBook(book));
    }

    @PutMapping("/updatebook/{id}")
    public ResponseEntity<Book> editBook(@PathVariable int id, @RequestBody String author)
    {
        return ResponseEntity.status(200).body(service.updateBook(id,author));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Book> delete(@PathVariable int id)
    {
        return ResponseEntity.status(200).body(service.deleteBook(id));
    }

    @GetMapping("/books/search")
    public ResponseEntity<Book> searchAuth(@RequestParam String author)
    {
        return ResponseEntity.status(200).body(service.searchAuth(author));
    }


    @GetMapping("/books/filter")
    public ResponseEntity<List<Book>> filter(@RequestParam double filter_price)
    {
        return ResponseEntity.status(200).body(service.filterBooks(filter_price));
    }

    @GetMapping("/noOfBooks")
    public ResponseEntity<Integer> noOfBooks()

    {
        return ResponseEntity.status(200).body(service.findNoOfBooks());
    }

    @GetMapping("/expBook")
    public ResponseEntity<Book> expensivBook()
    {
        return ResponseEntity.status(200).body(service.expBook());
    }


}

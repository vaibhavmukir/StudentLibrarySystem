package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository repository;

    public Book saveBook(Book book){
        return repository.save(book);
    }

    public List<Book> getAllBooks(){
        return repository.findAll();
    }
    public Book updateBook(Long id, Book book){

        Book oldBook = repository.findById(id).orElseThrow();

        oldBook.setTitle(book.getTitle());
        oldBook.setAuthor(book.getAuthor());
        oldBook.setPrice(book.getPrice());

        return repository.save(oldBook);
    }

    public String deleteBook(Long id){
        repository.deleteById(id);
        return "Book Deleted";
    }
}
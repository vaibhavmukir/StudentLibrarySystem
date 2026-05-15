package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Book;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.BookService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private BookService bookService;

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/book")
    public Book addBook(@RequestBody Book book){
        return bookService.saveBook(book);
    }

    @PutMapping("/book/{id}")
    public Book updateBook(@PathVariable Long id,
                           @RequestBody Book book){
        return bookService.updateBook(id, book);
    }

    @DeleteMapping("/book/{id}")
    public String deleteBook(@PathVariable Long id){
        return bookService.deleteBook(id);
    }

    @GetMapping("/students")
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
}
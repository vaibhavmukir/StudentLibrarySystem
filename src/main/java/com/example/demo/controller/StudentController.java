package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import com.example.demo.entity.Book;
import com.example.demo.entity.Student;
import com.example.demo.repository.BookRepository;
import com.example.demo.repository.StudentRepository;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private StudentRepository studentRepository;
    
    @PostMapping("/create")
    public Student createStudent(@RequestBody Student student){

        return studentRepository.save(student);
    }

    @GetMapping("/books")
    public List<Book> getBooks(){
        return bookRepository.findAll();
    }

       
    @GetMapping("/profile/{id}")
    public Student getStudentProfile(@PathVariable Long id,
                                     Authentication authentication){

   
        String username = authentication.getName();

       
        Student student =
                studentRepository.findByUsername(username);

     
        Long loggedInStudentId = student.getId();


        if(!loggedInStudentId.equals(id)){
            throw new RuntimeException(
                    "You can only view your own profile");
        }

        return studentRepository.findById(id).orElseThrow();
    }

    @PostMapping("/purchase/{bookId}")
    public String purchaseBook(@PathVariable Long bookId){
        return "Book Purchased Successfully : " + bookId;
    }
}
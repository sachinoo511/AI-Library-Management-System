package com.pineaster.lms.service;

import com.pineaster.lms.entity.Books;
import com.pineaster.lms.Recommendation.repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private BookRepo bookRepo;

    @Autowired
    public BookService( BookRepo bookRepo){
        this.bookRepo = bookRepo;

    }

    public List<Books> getAllBooks(){
        return  bookRepo.findAll();

    }

    public Books getBookById(int id){
        return  bookRepo.findById(id).orElseThrow(() -> new RuntimeException("Given id is incorrect"));

    }


    public Books saveAndUpdate(Books book){

        return bookRepo.save(book);
    }

    public void deleteById(int id){

        bookRepo.findById(id).orElseThrow(() ->new  RuntimeException("Given id is not correct"));

        bookRepo.deleteById(id);

    }
}

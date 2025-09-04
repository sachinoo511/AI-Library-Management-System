package com.pineaster.lms.service;

import com.pineaster.lms.entity.Author;
import com.pineaster.lms.Recommendation.repo.AuthorReo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private AuthorReo authorReo;

    @Autowired
    public AuthorService( AuthorReo authorReo){
        this.authorReo = authorReo;

    }
    public List<Author> getAllAuthor(){
        return  authorReo.findAll();

    }

    public Author getAuthorById(int id){
        return  authorReo.findById(id).orElseThrow(() -> new RuntimeException("Given id is incorrect"));

    }


    public Author saveAndUpdate(Author author){

        return authorReo.save(author);
    }

    public void deleteById(int id){

         authorReo.findById(id).orElseThrow(() ->new  RuntimeException("Given id is not correct"));

        authorReo.deleteById(id);

    }


}

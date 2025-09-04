package com.pineaster.lms.controller;

import com.pineaster.lms.entity.Author;
import com.pineaster.lms.exception.AuthorNotFoundException;
import com.pineaster.lms.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping
    public List<Author> listAuthor() {
        return authorService.getAllAuthor();
    }

    @GetMapping("/{id}")
    public Author getAuthor(@PathVariable int id) {
        Author author = authorService.getAuthorById(id);
        if (author == null) {
            throw new AuthorNotFoundException("Author with id " + id + " not found");
        }
        return author;
    }

    @PostMapping
    public Author saveAuthor(@RequestBody Author author) {
        return authorService.saveAndUpdate(author);
    }

    @PutMapping("/{id}")
    public Author updateAuthor(@PathVariable int id, @RequestBody Author author) {
        Author existingAuthor = authorService.getAuthorById(id);
        if (existingAuthor == null) {
            throw new AuthorNotFoundException("Author with id " + id + " not found");
        }

        author.setId(id);
        return authorService.saveAndUpdate(author);
    }

    @DeleteMapping("/{id}")
    public void deleteAuthor(@PathVariable int id) {
        Author existingAuthor = authorService.getAuthorById(id);
        if (existingAuthor == null) {
            throw new AuthorNotFoundException("Author with id " + id + " not found");
        }

        authorService.deleteById(id);
    }
}

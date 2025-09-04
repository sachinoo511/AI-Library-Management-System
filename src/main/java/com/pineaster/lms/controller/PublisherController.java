package com.pineaster.lms.controller;

import com.pineaster.lms.entity.Category;
import com.pineaster.lms.entity.Publisher;
import com.pineaster.lms.service.CategoryService;
import com.pineaster.lms.service.PublisherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/publisher")
public class PublisherController {

    @Autowired
    private PublisherService publisherService;

    @GetMapping
    public List<Publisher> listPublisher() {
        return publisherService.getPublisher();
    }

    @GetMapping("/{id}")
    public Publisher getCategory(@PathVariable int id) {
        return publisherService.getPublisherById(id);
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Publisher saveCategory(@RequestBody Publisher publisher) {
        return publisherService.saveOrUpdate(publisher);
    }

    @PutMapping("/{id}")
    public Publisher updateCategory(@PathVariable int id, @RequestBody Publisher publisher) {
        Publisher existPublisher = publisherService.getPublisherById(id);
        if (existPublisher == null) {
            return null; // Alternatively, you could throw an exception
        }
        publisher.setId(id);
        return publisherService.saveOrUpdate(publisher);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePublisher(@PathVariable int id) {
        publisherService.deleteById(id);
    }
}

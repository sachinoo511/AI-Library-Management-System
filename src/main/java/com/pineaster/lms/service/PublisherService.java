package com.pineaster.lms.service;

import com.pineaster.lms.entity.Publisher;
import com.pineaster.lms.Recommendation.repo.PublisherReo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublisherService {

    private PublisherReo publisherReo;

    @Autowired
    public  PublisherService ( PublisherReo publisherReo){
        this.publisherReo = publisherReo;

    }

    public List<Publisher> getPublisher(){
        return  publisherReo.findAll();
    }

    public  Publisher  getPublisherById(int id){

        return publisherReo.findById(id).orElseThrow(() -> new RuntimeException("Given id is incorrect"));

    }

    public Publisher saveOrUpdate(Publisher publisher){

        return publisherReo.save(publisher);
    }

    public void deleteById(int id){

        publisherReo.findById(id).orElseThrow(() -> new RuntimeException("Given id is incorrect"));

        publisherReo.deleteById(id);

    }

}

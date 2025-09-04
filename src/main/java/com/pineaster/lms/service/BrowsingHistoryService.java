package com.pineaster.lms.service;

import com.pineaster.lms.entity.Books;
import com.pineaster.lms.entity.BrowsingHistory;
import com.pineaster.lms.entity.User;

import com.pineaster.lms.Recommendation.repo.BookRepo;
import com.pineaster.lms.Recommendation.repo.BrowsingRepo;
import com.pineaster.lms.Recommendation.repo.UserReo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BrowsingHistoryService {

    @Autowired
    private BrowsingRepo browsingRepo;

    @Autowired
    private UserReo userReo;

    @Autowired
    private BookRepo bookRepo;

    // Method to log a new book view
    public BrowsingHistory logBookView(Integer userId, Integer bookId) {
        Optional<User> userOpt = userReo.findById(userId);
        Optional<Books> bookOpt = bookRepo.findById(bookId);

        if (userOpt.isPresent() && bookOpt.isPresent()) {
            BrowsingHistory history = new BrowsingHistory(userOpt.get(), bookOpt.get(), LocalDateTime.now());
            return browsingRepo.save(history);
        }

        return null; // or throw a custom exception if user or book is not found
    }

    // Method to retrieve browsing history by user ID
    public List<BrowsingHistory> getBrowsingHistoryByUserId(Integer userId) {
        return browsingRepo.findByUser_UserId(userId);
    }
}

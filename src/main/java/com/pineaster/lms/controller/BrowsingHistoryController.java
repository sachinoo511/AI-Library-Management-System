package com.pineaster.lms.controller;

import com.pineaster.lms.entity.BrowsingHistory;
import com.pineaster.lms.service.BrowsingHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/history")
public class BrowsingHistoryController {

    @Autowired
    private BrowsingHistoryService browsingHistoryService;

    // Endpoint to log a new book view for a user
    @PostMapping("/view")
    public ResponseEntity<BrowsingHistory> logBookView(@RequestParam Integer userId, @RequestParam Integer bookId) {
        BrowsingHistory history = browsingHistoryService.logBookView(userId, bookId);
        if (history != null) {
            return new ResponseEntity<>(history, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint to retrieve browsing history by user ID
    @GetMapping("/browsing/{userId}")
    public ResponseEntity<List<BrowsingHistory>> getBrowsingHistoryByUserId(@PathVariable Integer userId) {
        List<BrowsingHistory> historyList = browsingHistoryService.getBrowsingHistoryByUserId(userId);
        if (historyList.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(historyList, HttpStatus.OK);
        }
    }
}

package com.pineaster.lms.controller;

import com.pineaster.lms.Recommendation.recommendationRequestData.RecommendationResponse;
import com.pineaster.lms.Recommendation.recommendationresponsedata.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recommendations")
public class BookController {

    @Autowired
    private RecommendationService recommendationService;

    @GetMapping("/{userId}")
    public ResponseEntity<?> getRecommendations(@PathVariable Integer userId,
                                                @RequestParam(defaultValue = "5") int numRecommendations) {
        try {
            RecommendationResponse recommendations = recommendationService.getBookRecommendations(userId, numRecommendations);
            return ResponseEntity.ok(recommendations);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching recommendations: " + e.getMessage());
        }
    }
}

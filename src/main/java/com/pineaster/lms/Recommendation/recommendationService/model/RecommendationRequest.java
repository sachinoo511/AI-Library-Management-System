package com.pineaster.lms.Recommendation.recommendationService.model;

public class RecommendationRequest {
    private Integer userId;
    private int numRecommendations;

    // Getters and Setters
    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public int getNumRecommendations() {
        return numRecommendations;
    }

    public void setNumRecommendations(int numRecommendations) {
        this.numRecommendations = numRecommendations;
    }
}

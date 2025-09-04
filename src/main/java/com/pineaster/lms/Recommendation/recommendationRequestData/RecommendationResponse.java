package com.pineaster.lms.Recommendation.recommendationRequestData;

import java.util.List;

public class RecommendationResponse {
    private List<Integer> recommendations;

    // Getters and Setters
    public List<Integer> getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(List<Integer> recommendations) {
        this.recommendations = recommendations;
    }
}
